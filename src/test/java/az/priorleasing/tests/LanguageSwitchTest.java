package az.priorleasing.tests;

import az.priorleasing.base.BaseTest;
import az.priorleasing.data.SiteData;
import az.priorleasing.data.SiteData.Language;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

/** AZ / RU / EN dil düymələri ilə keçidləri yoxlayır. */
public class LanguageSwitchTest extends BaseTest {

    @DataProvider(name = "pairs")
    public Object[][] pairs() {
        List<Object[]> rows = new ArrayList<>();
        for (Language from : SiteData.LANGUAGES) {
            for (Language to : SiteData.LANGUAGES) {
                if (from != to) rows.add(new Object[]{from, to});
            }
        }
        return rows.toArray(Object[][]::new);
    }

    @DataProvider(name = "languages")
    public Object[][] languages() {
        return SiteData.LANGUAGES.stream().map(l -> new Object[]{l}).toArray(Object[][]::new);
    }

    @Test(dataProvider = "pairs", description = "Bir dildən digərinə keçid")
    public void switchLanguage(Language from, Language to) {
        open(from.homePath());
        clickLanguageAndVerify(to);
    }

    @Test(description = "Ardıcıl keçid: AZ -> EN -> RU -> AZ")
    public void fullLanguageCycle() {
        open(SiteData.AZ.homePath());
        clickLanguageAndVerify(SiteData.EN);
        clickLanguageAndVerify(SiteData.RU);
        clickLanguageAndVerify(SiteData.AZ);
    }

    @Test(description = "Daxili səhifədən (Əlaqə) dil dəyişmək")
    public void switchLanguageFromInnerPage() {
        open("/az/elaqe");
        clickLanguageAndVerify(SiteData.EN);
        clickLanguageAndVerify(SiteData.RU);
    }

    @Test(dataProvider = "languages", description = "<html lang> atributu səhifənin dilinə uyğundur")
    public void htmlLangAttributeMatches(Language lang) {
        open(lang.homePath());
        String htmlLang = getDriver().findElement(By.tagName("html")).getDomAttribute("lang");
        Assert.assertNotNull(htmlLang, "<html> elementində lang atributu yoxdur");
        Assert.assertTrue(htmlLang.toLowerCase().startsWith(lang.code()),
                "Gözlənilən lang='" + lang.code() + "', alınan: '" + htmlLang + "'");
    }

    private void clickLanguageAndVerify(Language to) {
        // "/en/main" həm "EN" düyməsində, həm "Main" menyusunda var - ona görə mətni dəqiq "EN" olanı seçirik
        WebElement btn = h.findLinkByHrefAndText(to.homePath(), to.label(), true);
        h.click(btn);
        h.waitForUrlContains("/" + to.code() + "/");
        h.closePopupIfPresent();

        Assert.assertTrue(getDriver().getTitle().contains(to.homeTitle()),
                to + " dilinə keçiddən sonra title: " + getDriver().getTitle());
        Assert.assertTrue(h.findVisibleLinkByText(to.aboutText()).isPresent(),
                to + " dilində menyu ('" + to.aboutText() + "') görünmür");
    }
}
