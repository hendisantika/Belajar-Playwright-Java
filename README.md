# Belajar-Playwright-Java

[![Java CI with Maven](https://github.com/hendisantika/Belajar-Playwright-Java/actions/workflows/maven.yml/badge.svg)](https://github.com/hendisantika/Belajar-Playwright-Java/actions/workflows/maven.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Playwright](https://img.shields.io/badge/Playwright-1.65.1-2EAD33?logo=playwright)

Kumpulan contoh belajar **browser automation & testing** menggunakan [Playwright for Java](https://playwright.dev/java/).

## Tech Stack

| Komponen        | Versi   |
|-----------------|---------|
| JDK             | 25      |
| Maven           | 3.9+    |
| Playwright      | 1.65.1  |
| JUnit Jupiter   | 6.1.3   |
| TestNG          | 7.12.0  |

## Struktur Project

```
src
├── main/java/id/co/pkp/App1.java          # contoh sederhana membuka browser
└── test/java/id/co/pkp
    ├── App1Test.java                      # kumpulan contoh test Playwright
    └── retry                              # contoh retry (TestNG IRetryAnalyzer) & pop-up
        ├── PopUpTest.java
        ├── Retry.java
        └── RetryAnalyzer.java
```

Contoh yang dibahas di `App1Test` antara lain: navigasi & title, placeholder, checkbox/dropdown,
tooltip, frame/iframe, dialog (alert/confirm/prompt), upload & download file, screenshot,
API request (`APIRequestContext`), soft assertion, dan assertion `PlaywrightAssertions`.

## Prasyarat

- JDK 25 (mis. `sdk install java 25-tem` via [SDKMAN!](https://sdkman.io/))
- Maven 3.9+

## Cara Menjalankan

Build & compile (tanpa menjalankan test):

```bash
mvn -B verify -DskipTests
```

Install browser Playwright (sekali saja):

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install --with-deps"
```

Jalankan semua test atau satu test tertentu:

```bash
mvn test
mvn test -Dtest=App1Test#test1
```

> **Catatan:** Sebagian besar test membuka browser dalam mode *headed* (`setHeadless(false)`),
> mengakses website publik, dan ada yang mengakses alamat jaringan internal. Test ini ditujukan
> untuk dijalankan secara lokal sebagai bahan belajar.

## CI/CD

- **GitHub Actions** (`.github/workflows/maven.yml`): build dengan JDK 25 (Temurin) untuk setiap
  push & pull request ke `main`. CI hanya meng-compile source main & test (`-DskipTests`) karena
  test e2e membutuhkan browser *headed* dan akses jaringan. Pada push ke `main`, dependency graph
  dikirim ke GitHub untuk meningkatkan kualitas alert Dependabot.
- **Dependabot** (`.github/dependabot.yml`): update mingguan (Senin 05:00 WIB) untuk Maven dan
  GitHub Actions, dengan pengelompokan PR (`playwright`, `test-libraries`, `maven-plugins`,
  `github-actions`), label otomatis, dan prefix commit conventional (`chore(deps)`, `chore(deps-dev)`, `ci(deps)`).

## Author

**Hendi Santika** — [s.id/hendisantika](https://s.id/hendisantika) · Telegram [@hendisantika34](https://t.me/hendisantika34)
