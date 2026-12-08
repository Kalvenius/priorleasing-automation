package az.priorleasing.tests;

import az.priorleasing.base.BaseTest;
import az.priorleasing.data.SiteData;
import az.priorleasing.data.SiteData.Language;
import az.priorleasing.data.SiteData.MenuItem;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Menyudakı hər linkə (alt menyular daxil) 3 dildə klikləyir
 * və düzgün səhifənin açıldığını yoxlayır.
 */
public class NavigationTest extends BaseTest {

    @DataProvider(name = "menu")
    public Object[][] menu() {
        return SiteData.MENU.stream().map(m -> new Object[]{m}).toArray(Object[][]::new);
    }

    @Test(dataProvider = "menu", description = "Menyu linki düzgün səhifəni açır")
    public void menuLinkOpensPage(MenuItem item) {
        Language lang = SiteData.byCode(item.lang());
        open(lang.homePath());

        // Alt menyudursa - əvvəlcə başlığın üzərinə gəl (hover) ki, açılsın
        if (item.parent() != null) {
            h.findVisibleLinkByText(item.parent()).ifPresent(h::hover);
        }

        // href + mətn ilə axtarırıq (məs. "/az/esas" həm "Əsas" menyusunda, həm "AZ" dil düyməsində var)
        WebElement link = h.findLinkByHrefAndText(item.path(), item.text(), false);
        h.click(link);
        h.waitForUrlContains(item.path());

        Assert.assertFalse(h.looksLikeErrorPage(),
                item + " -> xəta səhifəsi açıldı: " + getDriver().getCurrentUrl());
        Assert.assertTrue(getDriver().getTitle().contains("Prior Leasing"),
                item + " -> title gözlənilən deyil: " + getDriver().getTitle());
    }
}
