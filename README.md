# DemoQA BDD Automation Framework

Selenium + Cucumber BDD automation framework for [demoqa.com](https://demoqa.com), built with Java, TestNG, and Maven.

---

## 🏗️ Tech Stack

| Tool              | Purpose                     |
|-------------------|-----------------------------|
| Java 11           | Programming language        |
| Selenium 4        | Browser automation          |
| Cucumber 7        | BDD framework               |
| TestNG            | Test runner                 |
| WebDriverManager  | Driver management           |
| ExtentReports 5   | HTML reports                |
| Allure            | Rich test reports           |
| Java Faker        | Test data generation        |
| Apache POI        | Excel data-driven tests     |
| Log4j2            | Logging                     |
| GitHub Actions    | CI/CD                       |

---

## 📁 Project Structure

```
demoqa-bdd-automation/
├── src/main/java/com/demoqa/
│   ├── base/               → DriverManager, BasePage
│   ├── pages/              → Page Object classes per section
│   │   ├── elements/
│   │   ├── forms/
│   │   ├── alerts_frames_windows/
│   │   ├── widgets/
│   │   ├── interactions/
│   │   └── bookstore/
│   ├── utils/              → ConfigReader, FakerUtils, ExcelUtils, etc.
│   └── constants/          → AppUrls
├── src/test/java/com/demoqa/
│   ├── hooks/              → @Before / @After Cucumber hooks
│   ├── stepdefinitions/    → Step Def classes per section
│   └── runners/            → CucumberRunner, SmokeRunner
├── src/test/resources/
│   ├── features/           → .feature files per section
│   └── testng-suites/      → XML suites (regression, smoke)
├── src/main/resources/
│   └── config/config.properties
├── reports/                → Generated reports (gitignored)
└── .github/workflows/      → GitHub Actions CI
```

---

## ▶️ Running Tests

**Run all regression tests:**
```bash
mvn clean test
```

**Run smoke tests only:**
```bash
mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testng-suites/smoke.xml
```

**Run specific tag:**
```bash
mvn clean test -Dcucumber.filter.tags="@TextBox"
```

**Run headless on Chrome:**
```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

**Run on Firefox:**
```bash
mvn clean test -Dbrowser=firefox
```

---

## 📊 Reports

After test execution, reports are generated at:

| Report          | Path                                       |
|-----------------|--------------------------------------------|
| Extent HTML     | `reports/extent-reports/ExtentReport.html` |
| Cucumber HTML   | `reports/cucumber-reports/cucumber-html-report.html` |
| Allure          | Run `mvn allure:serve` to open in browser  |

---

## 🏷️ Tag Strategy

| Tag                    | Scope                         |
|------------------------|-------------------------------|
| `@Smoke`               | Critical path tests           |
| `@Regression`          | All tests                     |
| `@Elements`            | Elements section              |
| `@Forms`               | Forms section                 |
| `@AlertsFramesWindows` | Alerts, Frames, Windows       |
| `@Widgets`             | Widgets section               |
| `@Interactions`        | Interactions section          |
| `@BookStore`           | Book Store application        |

---

## 🔧 Configuration

Edit `src/main/resources/config/config.properties`:

```properties
base.url=https://demoqa.com
browser=chrome
headless=false
implicit.wait=10
explicit.wait=20
```
