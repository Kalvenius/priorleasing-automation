package az.priorleasing.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

/** Gözləmə, klik, hover və popup bağlama üçün köməkçi metodlar. */
public class Helpers {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebDriverWait shortWait;
    private final long slowMo;

    public Helpers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        this.slowMo = Long.parseLong(System.getProperty("slowMo", "500"));
    }

    /** Testə baxa bilməyiniz üçün addımlar arası qısa fasilə. */
    public void pause() {
        if (slowMo <= 0) return;
        try {
            Thread.sleep(slowMo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void waitForPageLoad() {
        wait.until(d -> "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
    }

    public void waitForUrlContains(String part) {
        wait.until(ExpectedConditions.urlContains(part));
    }

    public boolean isShown(WebElement el) {
        try {
            return el.isDisplayed();
        } catch (WebDriverException e) {
            return false;
        }
    }

    /** Reklam/kampaniya popup-ı açılarsa onu bağlamağa çalışır. Popup yoxdursa heç nə etmir. */
    public void closePopupIfPresent() {
        List<By> candidates = List.of(
                By.cssSelector(".modal.show .close, .modal.show .btn-close, .modal.show [data-dismiss='modal'],"
                        + " .modal.show [data-bs-dismiss='modal'], .fancybox-close-small, .mfp-close,"
                        + " [class*='popup'] [class*='close'], [class*='modal'] [class*='close']"),
                By.xpath("//*[self::button or self::span or self::a or self::div]"
                        + "[normalize-space(text())='X' or normalize-space(text())='×' or normalize-space(text())='✕']")
        );
        for (By by : candidates) {
            for (WebElement el : driver.findElements(by)) {
                if (isShown(el)) {
                    try {
                        el.click();
                        pause();
                        return;
                    } catch (WebDriverException ignored) {
                        // növbəti namizədi yoxla
                    }
                }
            }
        }
        try {
            new Actions(driver).sendKeys(Keys.ESCAPE).perform();
        } catch (WebDriverException ignored) {
        }
    }

    private By linkByHref(String hrefEnding) {
        return By.cssSelector("a[href$='" + hrefEnding + "'], a[href$='" + hrefEnding + "/']");
    }

    /** href-i verilən path ilə bitən linki tapır. Görünən varsa onu, yoxdursa ilk tapılanı qaytarır. */
    public WebElement findLinkByHref(String hrefEnding) {
        By by = linkByHref(hrefEnding);
        wait.until(ExpectedConditions.presenceOfElementLocated(by));
        List<WebElement> all = driver.findElements(by);
        return all.stream().filter(this::isShown).findFirst().orElse(all.get(0));
    }

    /**
     * href-i path ilə bitən VƏ mətni verilən mətnə uyğun gələn linki tapır.
     * exact=true - mətn tam bərabər olmalıdır (məs. dil düyməsi "EN"), false - mətnin içində olmalıdır.
     */
    public WebElement findLinkByHrefAndText(String hrefEnding, String text, boolean exact) {
        By by = linkByHref(hrefEnding);
        String wanted = text.toLowerCase();
        List<WebElement> found = new WebDriverWait(driver, Duration.ofSeconds(15)).withMessage("Link tapılmadı: href=" + hrefEnding + ", mətn='" + text + "'")
                .until(d -> {
                    List<WebElement> matches = d.findElements(by).stream().filter(el -> {
                        String t = String.valueOf(el.getDomProperty("textContent")).trim().toLowerCase();
                        return exact ? t.equals(wanted) : t.contains(wanted);
                    }).toList();
                    return matches.isEmpty() ? null : matches;
                });
        return found.stream().filter(this::isShown).findFirst().orElse(found.get(0));
    }

    public List<WebElement> findLinksByHref(String hrefEnding) {
        return driver.findElements(linkByHref(hrefEnding));
    }

    /** Dəqiq mətni olan görünən linki tapır (məs. menyuda "Haqqımızda"). */
    public Optional<WebElement> findVisibleLinkByText(String text) {
        List<WebElement> els = driver.findElements(By.xpath("//a[normalize-space(.)='" + text + "']"));
        return els.stream().filter(this::isShown).findFirst();
    }

    public void hover(WebElement el) {
        scrollTo(el);
        new Actions(driver).moveToElement(el).perform();
        pause();
    }

    public void scrollTo(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }

    /** Elementə real klik edir; mümkün olmasa (gizli/üst-üstə düşmə) JavaScript ilə klik edir. */
    public void click(WebElement el) {
        scrollTo(el);
        pause();
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(el)).click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
        waitForPageLoad();
        pause();
    }

    /** Səhifənin xəta səhifəsi olmadığını yoxlamaq üçün sadə meyar. */
    public boolean looksLikeErrorPage() {
        String title = driver.getTitle().toLowerCase();
        String body = driver.findElement(By.tagName("body")).getText().toLowerCase();
        return title.contains("404") || title.contains("not found") || title.contains("500")
                || body.contains("404 not found") || body.contains("server error")
                || body.contains("səhifə tapılmadı") || body.contains("страница не найдена");
    }
}
