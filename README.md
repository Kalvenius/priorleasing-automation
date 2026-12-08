# Prior Leasing - UI Automation (Java + Selenium + TestNG)

[![UI Tests](https://github.com/Kalvenius/priorleasing-automation/actions/workflows/ui-tests.yml/badge.svg)](https://github.com/Kalvenius/priorleasing-automation/actions/workflows/ui-tests.yml)

https://priorleasing.az saytı üçün avtomatlaşdırılmış UI testləri.

## Nə yoxlanılır

| Test sinfi | Yoxlama |
|---|---|
| `HomePageTest` | Ana səhifə AZ / RU / EN dillərində açılır, title, menyu, loqo |
| `NavigationTest` | Menyudakı bütün linklərə (alt menyular daxil) 3 dildə klik edir (51 link) |
| `ButtonsTest` | Loqo, "Ətraflı" buttonları, kataloq kartları, WhatsApp, telefon, sosial şəbəkələr |
| `LanguageSwitchTest` | AZ⇄RU⇄EN keçidləri (6 kombinasiya), ardıcıl keçid, daxili səhifədən keçid, `<html lang>` |
| `BrokenLinksTest` | Hər dildə ana səhifədəki bütün daxili linklərin HTTP statusu (< 400) |

Test uğursuz olarsa, ekran şəkli `target/screenshots/` qovluğuna yazılır.

## Layihənin strukturu

```
priorleasing-automation/
├── pom.xml                     # Maven asılılıqları (Selenium, TestNG)
├── testng.xml                  # Hansı testlərin işləyəcəyi
└── src/test/java/az/priorleasing/
    ├── base/BaseTest.java      # Brauzerin açılıb-bağlanması
    ├── data/SiteData.java      # Menyu linkləri, dillər, kataloq
    ├── utils/Helpers.java      # Klik, hover, gözləmə, popup bağlama
    ├── utils/ScreenshotListener.java
    └── tests/                  # Testlər
```

## Tələblər

1. **JDK 17 və ya daha yeni**: https://adoptium.net (quraşdırarkən "Set JAVA_HOME" seçin)
2. **Maven**: https://maven.apache.org/download.cgi. Zip-i açın, `bin` qovluğunu PATH-a əlavə edin.
   (IntelliJ IDEA istifadə edirsinizsə, Maven onun içində var, ayrıca quraşdırmaq lazım deyil.)
3. **Google Chrome**

Yoxlamaq üçün:
```
java -version
mvn -version
```

> ChromeDriver-i yükləmək lazım deyil. Selenium 4 onu özü yükləyir.

## İşə salmaq

### IntelliJ IDEA ilə (ən asan yol)
1. `File → Open` → `priorleasing-automation` qovluğunu seçin (Maven layihəsi kimi açılacaq).
2. Asılılıqların yüklənməsini gözləyin.
3. `testng.xml` üzərində sağ klik → **Run**. Və ya hər hansı test sinfinin yanındakı yaşıl ▶ düyməsini basın.

### Terminaldan
```
cd priorleasing-automation
mvn test
```

Bir test sinfini işə salmaq:
```
mvn test -Dtest=LanguageSwitchTest
```

Parametrlər:
```
mvn test -Dheadless=true          # brauzer pəncərəsi açılmadan (sürətli)
mvn test -DslowMo=1500            # hər addımdan sonra 1.5 saniyə gözləmə (izləmək üçün)
mvn test -DslowMo=0               # gözləmə olmadan
mvn test -Dbrowser=firefox        # chrome | firefox | edge
```

Nəticələr: `target/surefire-reports/index.html`

## Qeydlər
- Selektorlar saytın link ünvanlarına (`href`) və mətnlərinə əsaslanır. Saytda menyu dəyişərsə, `SiteData.java` faylını yeniləyin.
- `htmlLangAttributeMatches` testi saytın `<html lang="..">` atributunu düzgün təyin edib-etmədiyini yoxlayır. Bu test uğursuz olarsa, səbəb saytın özündəki çatışmazlıq ola bilər.

---

## GitHub-a əlavə etmək

### 1. GitHub-da yeni repo yaradın
https://github.com/new → Repository name: `priorleasing-automation` → **Create repository**.
README, .gitignore və ya license **əlavə etməyin** (bunlar layihədə artıq var).

### 2. Terminalda layihə qovluğunda
```
cd C:\Users\kamran.aliyev\Desktop\Automation\priorleasing-automation

git init
git add .
git commit -m "Prior Leasing UI automation testləri"
git branch -M main
git remote add origin https://github.com/<İSTİFADƏÇİ_ADINIZ>/priorleasing-automation.git
git push -u origin main
```
`<İSTİFADƏÇİ_ADINIZ>` yerinə GitHub istifadəçi adınızı yazın.

İlk `push` zamanı brauzerdə GitHub girişi soruşula bilər. Parol əvəzinə **Personal Access Token**
istənərsə: GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic) → Generate new token
(`repo` icazəsini seçin) və tokeni parol kimi daxil edin.

### 3. Sonrakı dəyişikliklər üçün
```
git add .
git commit -m "Dəyişikliyin qısa təsviri"
git push
```

