package step;

import config.env;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;

public class hooks extends env {
    @Before
    public void before() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        // Stops Chrome's "change your password" pop-up, which covers the page after login
        options.setExperimentalOption("prefs", Map.of("profile.password_manager_leak_detection", false));
        // Run with -Dheadless=true to hide the browser, for example in CI
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        // Selenium finds or downloads the ChromeDriver that matches the installed Chrome
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @After
    public void after(Scenario scenario) throws IOException {
        if (driver == null) {
            return;
        }
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Path folder = Files.createDirectories(Path.of("target", "screenshots"));
                Files.write(folder.resolve(scenario.getName().replaceAll("[^A-Za-z0-9]+", "-") + ".png"), screenshot);
            }
        } finally {
            driver.quit();
            driver = null;
        }
    }
}
