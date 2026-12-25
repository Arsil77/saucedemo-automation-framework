# SauceDemo Automation Framework

![Run Selenium Tests](https://github.com/Arsil77/saucedemo-automation-framework/actions/workflows/ci.yml/badge.svg)

A Selenium + Java test automation framework built for SauceDemo, covering login, cart, and checkout flows using the Page Object Model design pattern, data-driven testing, and automated HTML reporting.

## Tech Stack

- Java 11
- Selenium WebDriver 4 - browser automation
- TestNG - test framework, assertions, data providers
- Maven - dependency management and build tool
- WebDriverManager - automatic browser driver management
- Extent Reports - HTML test execution reports with screenshots on failure

## Project Structure

- `src/main/java/pages/` - Page Object classes (LoginPage, ProductsPage, CartPage, CheckoutPage)
- `src/test/java/base/` - BaseTest.java (shared setup/teardown + reporting hooks)
- `src/test/java/test/` - Test classes (LoginTest, DataDrivenLoginTest, CheckoutTest)
- `src/test/java/utils/` - ExtentReportManager.java
- `reports/sample-report.html` - Sample Extent Report
- `pom.xml` - Maven configuration

## Test Coverage

| Test Class | Scenario |
|---|---|
| LoginTest | Valid login shows products page |
| LoginTest | Invalid login shows error message |
| DataDrivenLoginTest | Login tested across 3 user types using TestNG DataProvider |
| CheckoutTest | Full end-to-end flow - login, add to cart, verify cart, checkout, order confirmation |

## Key Framework Features

- Page Object Model (POM) - locators and page actions separated from test logic for maintainability
- Explicit waits (WebDriverWait + ExpectedConditions) - reliable synchronization instead of hard-coded sleeps
- Data-driven testing - TestNG DataProvider runs the same test logic across multiple input sets
- Automatic HTML reporting - Extent Reports generates a timestamped report after every run, with automatic screenshot capture on test failure
- Reusable BaseTest class - shared browser setup/teardown across all test classes via inheritance

## How to Run

Prerequisites: Java 11+, Maven, Google Chrome

git clone https://github.com/Arsil77/saucedemo-automation-framework.git
cd saucedemo-automation-framework
mvn clean test

After the run completes, open the generated report at reports/TestReport_<timestamp>.html in a browser.

## Sample Report

![Sample Extent Report](./reports/report-screenshot.png)

A full sample report is also available at `reports/sample-report.html` — download and open it in a browser to explore interactively.

## About This Project

This project was built as part of my learning journey into test automation, applying core Selenium and TestNG concepts (Page Object Model, explicit waits, data-driven testing, and reporting) on a realistic e-commerce workflow.

## Author

Arsil
GitHub: https://github.com/Arsil77
