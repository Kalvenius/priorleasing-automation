package az.priorleasing.data;

import java.util.List;

/** Saytın menyu strukturu və dil məlumatları (priorleasing.az-dan götürülüb). */
public final class SiteData {

    private SiteData() {
    }

    /** code = "az", homePath = dilin ana səhifəsi, homeTitle = <title>-da olan söz, aboutText = menyuda yoxlanacaq mətn. */
    public record Language(String code, String label, String homePath, String homeTitle, String aboutText) {
        @Override
        public String toString() {
            return label;
        }
    }

    /** parent = açılan menyunun başlığı (yoxdursa null). */
    public record MenuItem(String lang, String parent, String text, String path) {
        @Override
        public String toString() {
            return lang.toUpperCase() + " | " + (parent == null ? "" : parent + " > ") + text;
        }
    }

    public static final Language AZ = new Language("az", "AZ", "/az/esas", "Əsas", "Haqqımızda");
    public static final Language RU = new Language("ru", "RU", "/ru/glavnaya", "Главная", "О нас");
    public static final Language EN = new Language("en", "EN", "/en/main", "Main", "About us");

    public static final List<Language> LANGUAGES = List.of(AZ, RU, EN);

    public static final List<MenuItem> MENU = List.of(
            // ---------- AZ ----------
            new MenuItem("az", null, "Əsas", "/az/esas"),
            new MenuItem("az", "Haqqımızda", "Şirkət haqqında", "/az/haqqimizda/shirket-haqqinda"),
            new MenuItem("az", "Haqqımızda", "Maliyyə hesabatları", "/az/haqqimizda/maliyye-hesabatlari"),
            new MenuItem("az", "Haqqımızda", "Rəhbərlik", "/az/haqqimizda/rehberlik"),
            new MenuItem("az", "Haqqımızda", "Vakansiyalar", "/az/vacancy"),
            new MenuItem("az", "Xidmətlər", "Lizinq alanlar üçün", "/az/xidmetler/lizinq-alanlar-uchun"),
            new MenuItem("az", "Xidmətlər", "Təchizatçılar üçün", "/az/xidmetler/techizatchilar-uchun"),
            new MenuItem("az", "Xidmətlər", "Texniki xidmət", "/az/xidmetler/texniki-xidmet"),
            new MenuItem("az", "Xidmətlər", "Sığorta", "/az/xidmetler/sigorta"),
            new MenuItem("az", "Xidmətlər", "Məsləhət", "/az/xidmetler/meslehet"),
            new MenuItem("az", "Xidmətlər", "B2B", "/az/xidmetler/b2b"),
            new MenuItem("az", null, "Bloq / Press", "/az/bloq-press"),
            new MenuItem("az", null, "Filiallar", "/az/filiallar"),
            new MenuItem("az", null, "İstiqraz", "/az/istiqraz"),
            new MenuItem("az", null, "Əlaqə", "/az/elaqe"),
            new MenuItem("az", null, "Kampaniyalar", "/az/kataloq/kampaniyalar"),
            new MenuItem("az", null, "Traktorunu yenilə", "/az/traktorunu-yenile"),

            // ---------- EN ----------
            new MenuItem("en", null, "Main", "/en/main"),
            new MenuItem("en", "About us", "About the company", "/en/about/about-company"),
            new MenuItem("en", "About us", "Financial reports", "/en/about/financial-statements"),
            new MenuItem("en", "About us", "Management", "/en/about/leadership"),
            new MenuItem("en", "About us", "Vacancies", "/en/vacancy"),
            new MenuItem("en", "Services", "For leasing customers", "/en/services/for-leasing-customers"),
            new MenuItem("en", "Services", "For suppliers", "/en/services/for-suppliers"),
            new MenuItem("en", "Services", "Technical service", "/en/services/technical-service"),
            new MenuItem("en", "Services", "Insurance", "/en/services/insurance"),
            new MenuItem("en", "Services", "Advice", "/en/services/advice"),
            new MenuItem("en", "Services", "B2B", "/en/services/b2b"),
            new MenuItem("en", null, "Blog / Press", "/en/blog-press"),
            new MenuItem("en", null, "Branches", "/en/branches"),
            new MenuItem("en", null, "Bond", "/en/bond"),
            new MenuItem("en", null, "Contact", "/en/contact"),
            new MenuItem("en", null, "Campaigns", "/en/catalogue/campaign"),
            new MenuItem("en", null, "Update your tractor", "/en/update-your-tractor"),

            // ---------- RU ----------
            new MenuItem("ru", null, "Главная", "/ru/glavnaya"),
            new MenuItem("ru", "О нас", "О компании", "/ru/o-nas/o-kompanii"),
            new MenuItem("ru", "О нас", "Финансовые отчеты", "/ru/o-nas/finansovie-otcheti"),
            new MenuItem("ru", "О нас", "Руководство", "/ru/o-nas/rukovodstvo"),
            new MenuItem("ru", "О нас", "Вакансии", "/ru/vacancy"),
            new MenuItem("ru", "Сервисы", "Для клиентов лизинга", "/ru/servisi/dlya-klientov-lizinqa"),
            new MenuItem("ru", "Сервисы", "Для поставщиков", "/ru/servisi/dlya-postavshikov"),
            new MenuItem("ru", "Сервисы", "Техническое обслуживание", "/ru/servisi/texnicheskoe-obslujivanie"),
            new MenuItem("ru", "Сервисы", "Страхование", "/ru/servisi/straxovanie"),
            new MenuItem("ru", "Сервисы", "Консультация", "/ru/servisi/konsultachiya"),
            new MenuItem("ru", "Сервисы", "B2B", "/ru/servisi/b2b"),
            new MenuItem("ru", null, "Блог / Пресса", "/ru/bloq-pressa"),
            new MenuItem("ru", null, "Филиалы", "/ru/filiali"),
            new MenuItem("ru", null, "Облигация", "/ru/obligaciya"),
            new MenuItem("ru", null, "Контакты", "/ru/kontakti"),
            new MenuItem("ru", null, "Акция", "/ru/katalog/akchii"),
            new MenuItem("ru", null, "Обнови свой трактор", "/ru/obnovi-svoy-traktor")
    );

    /** Ana səhifədəki kataloq kateqoriyaları (AZ). */
    public static final List<String> AZ_CATALOG_TILES = List.of(
            "/az/kataloq/kt-texnikasi/traktor",
            "/az/kataloq/kt-texnikasi/kombayn",
            "/az/kataloq/aqreqatlar",
            "/az/kataloq/tikinti-texnikasi",
            "/az/kataloq/avtomobiller",
            "/az/kataloq/diger/anbar",
            "/az/kataloq/yeni-mehsullar",
            "/az/kataloq/ikinci-el-texnikalar",
            "/az/kataloq/seasons"
    );

    /** Footer-dəki sosial şəbəkə linkləri (href-in bir hissəsi). */
    public static final List<String> SOCIAL_LINKS = List.of(
            "facebook.com/prior.az",
            "instagram.com/prior.az",
            "linkedin.com/company/prior-az",
            "youtube.com/channel/",
            "tiktok.com/@prior.az"
    );

    public static Language byCode(String code) {
        return LANGUAGES.stream().filter(l -> l.code().equals(code)).findFirst().orElseThrow();
    }
}
