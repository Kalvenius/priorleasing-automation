package az.priorleasing.tests;

import az.priorleasing.base.BaseTest;
import az.priorleasing.data.SiteData;
import az.priorleasing.data.SiteData.Language;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Ana səhifədəki bütün daxili linklərin işlək olduğunu (HTTP status < 400) yoxlayır. */
public class BrokenLinksTest extends BaseTest {

    private static final HttpClient HTTP = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(15))
            .build();

    @DataProvider(name = "languages")
    public Object[][] languages() {
        return SiteData.LANGUAGES.stream().map(l -> new Object[]{l}).toArray(Object[][]::new);
    }

    @Test(dataProvider = "languages", description = "Ana səhifədə qırılmış daxili link yoxdur")
    public void noBrokenInternalLinks(Language lang) {
        open(lang.homePath());

        Set<String> urls = new LinkedHashSet<>();
        for (WebElement a : getDriver().findElements(By.cssSelector("a[href]"))) {
            String href = a.getDomProperty("href"); // brauzer bunu tam URL-ə çevirir
            if (href == null || !href.startsWith("http")) continue;
            try {
                URI uri = URI.create(href.split("#")[0]);
                if (uri.getHost() != null && uri.getHost().endsWith("priorleasing.az")) {
                    urls.add(uri.toString());
                }
            } catch (IllegalArgumentException ignored) {
                // səhv formatlı href - aşağıda ayrıca sayılmır
            }
        }
        Assert.assertFalse(urls.isEmpty(), "Səhifədə daxili link tapılmadı");

        List<String> broken = new ArrayList<>();
        for (String url : urls) {
            try {
                HttpRequest req = HttpRequest.newBuilder(URI.create(url))
                        .timeout(Duration.ofSeconds(30))
                        .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/131.0 Safari/537.36")
                        .GET()
                        .build();
                int status = HTTP.send(req, HttpResponse.BodyHandlers.discarding()).statusCode();
                // 403/429 - adətən bot qorunması (Cloudflare), qırılmış link sayılmır
                if (status >= 400 && status != 403 && status != 429) {
                    broken.add(status + "  " + url);
                }
            } catch (Exception e) {
                broken.add("ERR  " + url + "  (" + e.getClass().getSimpleName() + ")");
            }
        }

        System.out.printf("[%s] %d daxili link yoxlandı, %d problemli%n", lang, urls.size(), broken.size());
        Assert.assertTrue(broken.isEmpty(), lang + " - qırılmış linklər:\n" + String.join("\n", broken));
    }
}
