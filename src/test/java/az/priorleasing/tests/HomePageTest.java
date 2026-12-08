package az.priorleasing.tests;

import az.priorleasing.base.BaseTest;
import az.priorleasing.data.SiteData;
import az.priorleasing.data.SiteData.Language;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

/** Ana səhifənin hər dildə açıldığını yoxlayır. */
public class HomePageTest extends BaseTest {

    @DataProvider(name = "languages")
    public Object[][] languages() {
        return SiteData.LANGUAGES.stream().map(l -> new Object[]{l}).toArray(Object[][]::new);
    }

    @Test(description = "Kök ünvan (/) Azərbaycan dilində ana səhifəni açır")
    public void rootOpensAzerbaijaniHome() {
        open("/");
        Assert.assertTrue(getDriver().getTitle().contains("Prior Leasing"),
                "Title-da 'Prior Leasing' yoxdur: " + getDriver().getTitle());
        Assert.assertTrue(h.findVisibleLinkByText(SiteData.AZ.aboutText()).isPresent(),
                "AZ menyusu görünmür ('" + SiteData.AZ.aboutText() + "')");
    }

    @Test(dataProvider = "languages", description = "Hər dildə ana səhifə, başlıq, menyu və loqo")
    public void homePageLoads(Language lang) {
        open(lang.homePath());

        String title = getDriver().getTitle();
        Assert.assertTrue(title.contains(lang.homeTitle()) && title.contains("Prior Leasing"),
                "Gözlənilən title '" + lang.homeTitle() + " | Prior Leasing', alınan: " + title);
        Assert.assertFalse(h.looksLikeErrorPage(), "Ana səhifə xəta səhifəsi kimi görünür");

        Assert.assertTrue(h.findVisibleLinkByText(lang.aboutText()).isPresent(),
                "Menyuda '" + lang.aboutText() + "' görünmür");

        List<WebElement> logos = getDriver().findElements(By.cssSelector("img[src*='logo']"));
        Assert.assertTrue(logos.stream().anyMatch(h::isShown), "Loqo görünmür");
    }
}
