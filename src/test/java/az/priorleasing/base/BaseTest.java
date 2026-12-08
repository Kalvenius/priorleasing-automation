package az.priorleasing.base;

import az.priorleasing.utils.Helpers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

/**
 * Bütün test sinifləri üçün ortaq baza.
 * Parametrlər (mvn test -D...):
 *   -Dbrowser=chrome|firefox|edge   (default: chrome)
 *   -Dheadless=true                 (brauzer pəncərəsi açılmadan)
 *   -DslowMo=500                    (hər addımdan sonra gözləmə, ms)
 *   -DbaseUrl=https://priorleasing.az
 */
public abstract class BaseTest {

    public static final String BASE_URL = System.getProperty("baseUrl", "https://priorleasing.az");

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    protected Helpers h;

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        WebDriver driver;
        switch (browser) {
            case "firefox" -> {
                FirefoxOptions o = new FirefoxOptions();
                if (headless) o.addArguments("-headless");
                driver = new FirefoxDriver(o);
            }
            case "edge" -> {
                EdgeOptions o = new EdgeOptions();
                if (headless) o.addArguments("--headless=new");
                o.addArguments("--window-size=1920,1080");
                driver = new EdgeDriver(o);
            }
            default -> {
                ChromeOptions o = new ChromeOptions();
                if (headless) o.addArguments("--headless=new");
                o.addArguments("--window-size=1920,1080", "--disable-notifications");
                driver = new ChromeDriver(o);
            }
        }
        // Selenium 4.6+ driveri (chromedriver və s.) özü yükləyir - əlavə heç nə lazım deyil.
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        DRIVER.set(driver);
        h = new Helpers(driver);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    /** Saytda path-i açır (məs. "/az/esas"), səhifənin yüklənməsini gözləyir və popup varsa bağlayır. */
    protected void open(String path) {
        getDriver().get(BASE_URL + path);
        h.waitForPageLoad();
        h.closePopupIfPresent();
    }
}
