# Enterprise-Grade Selenium Automation Framework

## Project Overview

This repository contains a robust, highly scalable, and thread-safe test automation framework built from scratch using **Java, Selenium WebDriver, TestNG, and Maven**.

The framework is designed to test the **LambdaTest E-Commerce Playground** application, simulating a real-world enterprise environment. It is architected to handle complex CI/CD pipeline integrations, parallel execution without state bleeding, dynamic test data generation, and comprehensive HTML reporting.

## Tech Stack

| Component | Technology | Version |
| --- | --- | --- |
| **Programming Language** | Java | 17+ |
| **Browser Automation** | Selenium WebDriver | 4.21.0 |
| **Test Engine / Runner** | TestNG | 7.10.2 |
| **Build & Dependency Tool** | Maven | 3.11.0 |
| **Test Data Generation** | JavaFaker | 1.0.2 |
| **Reporting Engine** | ExtentReports | 5.1.1 |
| **Logging** | Log4j2 | 2.23.1 |

---

## Framework Architecture & Design Patterns

This project moves beyond standard scripting by strictly adhering to enterprise design patterns and coding standards:

* **Page Object Model (POM):** Achieves strict separation of locators and test execution logic to ensure high maintainability. PageFactory is intentionally avoided to prevent premature proxy evaluation and `StaleElementReferenceException` on dynamic React/Angular DOMs.
* **Factory Design Pattern:** Delegates the instantiation logic of browser binaries to a dedicated `DriverFactory`, decoupling browser setup from test logic.
* **ThreadLocal Parallelism:** Implements custom `ThreadLocal` wrappers in the `DriverManager` to completely isolate WebDriver instances and ExtentTest logs per CPU thread, enabling safe parallel execution.
* **Data-Driven Testing (DDT):** Integrates TestNG `@DataProvider` with `JavaFaker` to dynamically generate unique user data, preventing database collisions and hardcoded test data.

---

## Directory Structure

```text
src
├── main
│   ├── java/com/automation
│   │   ├── base       (Abstract UI interactions)
│   │   ├── config     (Configuration properties reader)
│   │   ├── driver     (Driver setup and ThreadLocal tracking)
│   │   ├── pages      (Application Page Objects)
│   │   ├── reports    (ExtentReports initialization and logging)
│   │   └── utils      (Waits, JS Executors, Data Generators)
│   └── resources
│       └── config.properties
└── test
    └── java/com/automation
        ├── dataprovider (TestNG Data Sources)
        ├── listeners    (Retry logic and Event listeners)
        └── tests        (Actual TestNG Test Classes)

```

### Core Components & Their Purpose

| Package / Component | Enterprise Purpose |
| --- | --- |
| **`ConfigReader`** | Reads `config.properties` via a static block to cache environment variables (URLs, timeouts) in RAM, avoiding expensive File I/O operations during test execution. |
| **`DriverManager`** | Secures the WebDriver within a `ThreadLocal` locker. This is the backbone of the framework's parallel execution capabilities, preventing race conditions. |
| **`BasePage`** | A wrapper class inherited by all Page Objects. It abstracts Selenium's raw interactions and embeds explicit `WaitUtils` into every click and sendKeys operation, virtually eliminating synchronization flakiness. |
| **`TestListener`** | Acts as an observer. It automatically triggers `ExtentReports` logging and intercepts `onTestFailure` events to capture Base64 screenshots without cluttering the test logic. |
| **`RetryAnalyzer`** | Intercepts failed tests and automatically retries them (configurable max retries) to differentiate between genuine application defects and flaky network infrastructure drops. |

---

## Key Features Implemented

### Selenium WebDriver Capabilities

* **Advanced Synchronization:** Total elimination of `Thread.sleep()`. Relies entirely on dynamic `WebDriverWait` and `ExpectedConditions` (Explicit Waits).
* **JavaScript Execution:** Implemented fallback `JSUtils` to handle overlapping elements, hidden shadow DOMs, and `ElementClickInterceptedException` handling.
* **Dynamic Locators:** Avoidance of absolute XPaths. Uses custom CSS selectors and relational axes XPaths to target hidden inputs via their styling labels.
* **Headless Execution:** Fully configured for CI/CD environments (Linux servers) utilizing Selenium 4's `--headless=new` arguments.

### TestNG Capabilities

* **Dynamic Data Providers:** Executing the same test script against multiple dynamically generated datasets.
* **Annotation Transformers:** Dynamically binding the `RetryAnalyzer` to all `@Test` methods at runtime via memory reflection, eliminating boilerplate code.
* **Soft & Hard Assertions:** Strategic use of `Assert` for critical prerequisites and `SoftAssert` for comprehensive UI validation, maximizing defect discovery per test run.
* **Suite Configuration:** Grouping and execution orchestration via `testng.xml`.

---

## Prerequisites

* Java Development Kit (JDK) 17 or higher
* Apache Maven installed and added to System PATH
* An IDE (IntelliJ IDEA recommended)
* Git for version control

---

## Setup & Installation

1. Clone the repository to your local machine:

```bash
git clone https://github.com/YourUsername/EnterpriseAutomationFramework.git

```

2. Navigate into the project directory:

```bash
cd EnterpriseAutomationFramework

```

3. Download all Maven dependencies:

```bash
mvn clean install -DskipTests

```

---

## Execution Instructions

The framework is highly flexible and can be executed in several ways depending on the target audience (Developers vs. CI/CD pipelines).

### Option 1: Via Maven Profiles (CI/CD Standard)

Execute the suites via the command line utilizing the `maven-surefire-plugin` profiles defined in the `pom.xml`.

```bash
mvn clean test -P regression

```

```bash
mvn clean test -P smoke

```

### Option 2: Via `testng.xml` (Local Suite Execution)

1. Open the project in IntelliJ IDEA.
2. Locate the `testng.xml` file in the root directory.
3. Right-click the file and select **Run '.../testng.xml'**.

### Option 3: Individual Test Execution (Debugging)

Tests can be triggered individually by clicking the green play button next to any `@Test` annotation in the `src/test/java/...` classes. The `BaseTest` is configured with an `@Optional` parameter to dynamically fall back to the `config.properties` settings when bypassing the XML suite.

---

## Configuration Management

Environment-specific data is centralized in `src/main/resources/config.properties`.

```properties
url=https://ecommerce-playground.lambdatest.io/
browser=chrome
headless=true
implicitWait=0
explicitWait=15

```

---

## Reporting & Screenshots

This framework uses **ExtentReports 5** for interactive, visually appealing HTML reporting.

* Reports are generated automatically in the root directory (`index.html`) after a suite run.
* **Base64 Image Encoding:** Upon a test failure, the `TestListener` captures the browser state as a Base64 string and embeds it directly into the HTML document. This ensures the report is highly portable and images do not break when emailed or viewed on different machines.

---

## Best Practices Followed

* **AAA Pattern (Arrange, Act, Assert):** Test classes are strictly structured for high readability.
* **Single Responsibility Principle (SRP):** Classes have one job (e.g., `DriverFactory` only creates drivers; `DriverManager` only tracks threads).
* **Defensive Programming:** The `ConfigReader` explicitly throws custom `RuntimeExceptions` if keys are missing, failing fast and cleanly.
* **Strict Encapsulation:** All WebElements inside Page Objects are declared `private` to prevent test-layer manipulation.

---

## Future Enhancements

* Integrate Docker and Selenium Grid for distributed cross-browser execution.
* Implement API validation (RestAssured) for hybrid UI/API end-to-end testing.
* Integrate a cloud execution platform (BrowserStack/SauceLabs) into the `DriverFactory`.

---