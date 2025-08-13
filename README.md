# Selenium Cucumber Framework for Property Turkey

This is a Maven-based Java Selenium test automation framework using Cucumber and Page Object Model (POM) for testing the Property Turkey PMS application.

## Project Structure

```
selenium-cucumber-framework/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── propertyturkey/
│       │           ├── pages/
│       │           │   ├── LoginPage.java
│       │           │   └── DashboardPage.java
│       │           ├── stepdefinitions/
│       │           │   └── LoginStepDefinitions.java
│       │           └── runners/
│       │               └── CucumberTestRunner.java
│       └── resources/
│           └── features/
│               └── LoginTest.feature
├── pom.xml
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser installed

## Dependencies

The project uses the following main dependencies:
- Selenium WebDriver 4.15.0
- Cucumber 7.14.0
- WebDriverManager 5.6.2
- JUnit 4.13.2

## Test Scenario

The framework implements the following test scenario:

1. Navigate to "https://pms.propertyturkey.com/"
2. Log in using email: "mohamad.adwords@gmail.com" and password: "qaz321"
3. After logging in, click the web element: `//div[@class=" card scale"]`
4. Then click the web element: `//a[@href="/en/admin/properties"]`
5. Verify that the user is navigated to the properties page

## Setup Instructions

1. Clone or download this project
2. Navigate to the project directory:
   ```bash
   cd selenium-cucumber-framework
   ```
3. Run the tests using Maven:
   ```bash
   mvn test
   ```

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run specific test runner:
```bash
mvn test -Dtest=CucumberTestRunner
```

### Run with specific tags:
```bash
mvn test -Dcucumber.filter.tags="@login"
```

## Test Reports

After running the tests, you can find the reports in:
- HTML Report: `target/cucumber-reports/cucumber-pretty.html`
- JSON Report: `target/cucumber-reports/CucumberTestReport.json`

## Page Object Model Structure

### LoginPage.java
- Handles login page interactions
- Contains methods for entering email, password, and clicking login button
- Uses explicit waits for better reliability

### DashboardPage.java
- Handles dashboard page interactions after login
- Contains methods for clicking card scale element and properties link
- Includes verification methods for page navigation

## Step Definitions

The `LoginStepDefinitions.java` class contains:
- Setup and teardown methods for WebDriver management
- Step definitions mapped to Gherkin scenarios
- Assertions for test verification

## Features

- **WebDriverManager**: Automatic browser driver management
- **Page Object Model**: Maintainable and reusable page classes
- **Explicit Waits**: Reliable element interactions
- **Cucumber BDD**: Human-readable test scenarios
- **HTML Reports**: Detailed test execution reports
- **Chrome Options**: Optimized browser configuration

## Browser Configuration

The framework is configured to use Chrome browser with the following options:
- Maximized window
- Disabled notifications
- Disabled popup blocking
- 10-second implicit wait

## Troubleshooting

1. **Chrome Driver Issues**: WebDriverManager will automatically download the appropriate Chrome driver version
2. **Element Not Found**: The framework uses explicit waits, but you may need to adjust wait times for slower networks
3. **Test Failures**: Check the HTML reports for detailed failure information

## Customization

To add new test scenarios:
1. Create new feature files in `src/test/resources/features/`
2. Add corresponding step definitions in `src/test/java/com/propertyturkey/stepdefinitions/`
3. Create new page objects in `src/test/java/com/propertyturkey/pages/` if needed
4. Update the test runner if necessary

## Contributing

When adding new features or tests:
- Follow the existing Page Object Model pattern
- Use explicit waits for element interactions
- Add appropriate assertions for test verification
- Update the README with any new dependencies or setup requirements 