# OrangeHRM web tests with Selenium

End-to-end tests for login and logout on the [OrangeHRM demo site](https://opensource-demo.orangehrmlive.com), an HR management system. The scenarios are written in Gherkin, and the element locators are kept in page objects.

The same site is also tested with Cypress in [automation-web-cypress-ci](https://github.com/fmuthrif/automation-web-cypress-ci).

## What is tested

| Feature | Scenario | Expected result |
| --- | --- | --- |
| Login | Valid username and password | The dashboard opens |
| Login | Log out from the user menu | The login page opens |

## Tools

- Java 21 and Maven
- Selenium WebDriver
- Cucumber with JUnit

## Run it

You need JDK 21, Google Chrome and the ChromeDriver version that matches your Chrome.

1. Clone the repository and open it in IntelliJ IDEA.
2. In `src/test/java/step/hooks.java`, change the `webdriver.chrome.driver` path to your ChromeDriver.
3. Run `src/test/java/runner/runAll.java`.

The runner only picks up scenarios tagged `@Test`. Add or remove the tag in the feature files to choose what runs.

## Where things are

```
src/test/resources/feature/   Scenarios: login and logout
src/test/java/step/           Step definitions and browser setup
src/test/java/object/         Page objects with the locators
src/test/java/config/         Shared driver and wait
src/test/java/runner/         Test runner
```

## Author

Fabian Muthrif, Software QA Engineer: [portfolio](https://fmuthrif.github.io) and [LinkedIn](https://www.linkedin.com/in/fmuthrif/)
