# Selenium to Playwright Migration

This repository demonstrates a flight-booking end-to-end automation flow while migrating from a legacy Selenium/TestNG test to a Playwright for Java implementation using a Page Object Model.

## What's inside

- **Playwright flow (active):**
  - `src/test/java/org/example/playwright/MyTest.java`
  - `BasePlaywrightTest` for Playwright/browser lifecycle
  - Page objects in `src/test/java/org/example/playwright/pages`
  - Test data loader and model in `util` and `data`
- **Legacy Selenium flow (reference):**
  - `src/test/java/org/example/selenium/FlightBooking.java`

## Why Playwright over Selenium in this project

- **Cleaner test setup:** `BasePlaywrightTest` centralizes browser/context/page lifecycle with less setup code.
- **Auto-waiting behavior:** Playwright waits for elements and assertions to become actionable/true, which reduces timing issues and flaky tests.
- **Built-in reliability features:** explicit locator assertions (`PlaywrightAssertions`) are used before actions, and they also benefit from auto-wait.
- **Ergonomic locators:** concise APIs like `getByText(...)`, `getByPlaceholder(...)`, and `locator(...)` make element targeting faster to write and easier to read.

## Tech stack

- Java
- Maven
- TestNG
- Playwright for Java
- Selenium (legacy test)

## Prerequisites

- Java 11+ (17 recommended)
- Maven 3.8+

## Project structure

```text
src/
  main/java/org/example/App.java
  test/java/org/example/playwright/
    BasePlaywrightTest.java
    MyTest.java
    pages/
      HomePage.java
      SearchResultsPage.java
      PassengerDetailsPage.java
    data/PassengerData.java
    util/TestDataProperties.java
  test/java/org/example/selenium/FlightBooking.java
  test/resources/testdata.properties
pom.xml
```

## Test data

The Playwright test reads values from:

`src/test/resources/testdata.properties`

You can update values like:
- `base.url`
- `passenger.title`
- `passenger.firstName`
- `passenger.lastName`
- `passenger.email`
- `passenger.mobileNumber`

## Running tests

Run the Playwright-based tests:

```bash
mvn test
```

The Playwright tests run Chromium in **headless** mode by default (`BasePlaywrightTest`).

## Notes on migration

- The Playwright version is cleaner and more maintainable through page objects and centralized test data.
- The Selenium test remains in the project as a migration baseline/reference.
