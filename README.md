# OrangeHRM web tests with Selenium

[![Selenium tests](https://github.com/fmuthrif/automation-orangehrm/actions/workflows/selenium.yml/badge.svg)](https://github.com/fmuthrif/automation-orangehrm/actions/workflows/selenium.yml)

End-to-end tests for login and logout on the [OrangeHRM demo site](https://opensource-demo.orangehrmlive.com), an HR management system. The scenarios are written in Gherkin, and the element locators are kept in page objects. GitHub Actions runs them on every push.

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
- GitHub Actions

## Run it

You need JDK 21, Maven and Google Chrome. Selenium gets the matching ChromeDriver by itself.

```bash
git clone https://github.com/fmuthrif/automation-orangehrm.git
cd automation-orangehrm
mvn test
```

To hide the browser, add `-Dheadless=true`. To run only the scenarios tagged `@Test`, add `-Dcucumber.filter.tags="@Test"`. In IntelliJ IDEA, you can also run `src/test/java/runner/runAll.java`.

When a scenario fails, its screenshot is saved in `target/screenshots`.

## Where things are

```
.github/workflows/           CI workflow
src/test/resources/feature/   Scenarios: login and logout
src/test/java/step/           Step definitions and browser setup
src/test/java/object/         Page objects with the locators
src/test/java/config/         Shared driver and wait
src/test/java/runner/         Test runner
```

## Author

Fabian Muthrif, Software QA Engineer: [portfolio](https://fmuthrif.github.io) and [LinkedIn](https://www.linkedin.com/in/fmuthrif/)
