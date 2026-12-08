package az.priorleasing.tests;

import az.priorleasing.base.BaseTest;
import az.priorleasing.data.SiteData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

/** Ana səhifədəki buttonları, kataloq kartlarını və əlaqə linklərini yoxlayır. */
public class ButtonsTest extends BaseTest {

    @Test(description = "Loqoya klik ana səhifəyə qaytarır")
    public void logoNavigatesHome() {
        open("/az/elaqe");
        List<WebElement> logos = getDriver().findElements(By.xpath("//a[.//img[contains(@src,'logo')]]"));
        WebElement logo = logos.stream().filter(h::isShown).findFirst()
                .orElseThrow(() -> new AssertionError("Görünən loqo linki tapılmadı"));

        h.click(logo);
        h.waitForUrlContains("/az");
        Assert.assertFalse(getDriver().getCurrentUrl().contains("elaqe"), "Loqo klikindən sonra səhifə dəyişmədi");
        Assert.assertTrue(getDriver().getTitle().contains("Prior Leasing"));
    }

    @Test(description = "'Ətraflı' buttonları mövcuddur, linkləri var və klik işləyir")
    public void detailsButtonsWork() {
        open(SiteData.AZ.homePath());
        List<WebElement> buttons = getDriver().findElements(By.xpath("//a[contains(normalize-space(.),'Ətraflı')]"));
        Assert.assertFalse(buttons.isEmpty(), "'Ətraflı' buttonu tapılmadı");

        for (WebElement b : buttons) {
            String href = b.getDomProperty("href");
            Assert.assertTrue(href != null && !href.isBlank(), "'Ətraflı' buttonunun linki boşdur");
        }

        WebElement first = buttons.stream().filter(h::isShown).findFirst().orElse(buttons.get(0));
        h.click(first);
        Assert.assertFalse(h.looksLikeErrorPage(), "'Ətraflı' klikindən sonra xəta səhifəsi: " + getDriver().getCurrentUrl());
    }

    @DataProvider(name = "catalogTiles")
    public Object[][] catalogTiles() {
        return SiteData.AZ_CATALOG_TILES.stream().map(p -> new Object[]{p}).toArray(Object[][]::new);
    }

    @Test(dataProvider = "catalogTiles", description = "Kataloq kartına klik müvafiq kataloq səhifəsini açır")
    public void catalogTileOpens(String path) {
        open(SiteData.AZ.homePath());
        WebElement tile = h.findLinkByHref(path);
        h.click(tile);
        h.waitForUrlContains(path);
        Assert.assertFalse(h.looksLikeErrorPage(), path + " -> xəta səhifəsi açıldı");
    }

    @Test(description = "WhatsApp buttonu düzgün nömrəyə yönləndirir")
    public void whatsappButtonPresent() {
        open(SiteData.AZ.homePath());
        List<WebElement> wa = getDriver().findElements(By.cssSelector("a[href*='wa.me']"));
        Assert.assertFalse(wa.isEmpty(), "WhatsApp buttonu tapılmadı");
        Assert.assertTrue(wa.get(0).getDomProperty("href").contains("994"), "WhatsApp nömrəsi düzgün deyil");
    }

    @Test(description = "Telefon (858) linki mövcuddur")
    public void phoneLinkPresent() {
        open(SiteData.AZ.homePath());
        List<WebElement> tel = getDriver().findElements(By.cssSelector("a[href^='tel:']"));
        Assert.assertFalse(tel.isEmpty(), "tel: linki tapılmadı");
    }

    @DataProvider(name = "social")
    public Object[][] social() {
        return SiteData.SOCIAL_LINKS.stream().map(s -> new Object[]{s}).toArray(Object[][]::new);
    }

    @Test(dataProvider = "social", description = "Footer-də sosial şəbəkə linkləri var")
    public void socialLinkPresent(String hrefPart) {
        open(SiteData.AZ.homePath());
        List<WebElement> links = getDriver().findElements(By.cssSelector("a[href*='" + hrefPart + "']"));
        Assert.assertFalse(links.isEmpty(), "Sosial link tapılmadı: " + hrefPart);
    }
}
