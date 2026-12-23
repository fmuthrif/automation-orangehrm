package step;

import config.env;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import object.login_object_orangeHRM;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class login_step_orangeHRM extends env {
    login_object_orangeHRM elementLogin = new login_object_orangeHRM();

    @Given("User is in login page")
    public void user_is_in_login_page() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLogin.getBtnLogin()));
        driver.findElement(elementLogin.getTxtUsername()).isDisplayed();
        driver.findElement(elementLogin.getTxtPassword()).isDisplayed();
        driver.findElement(elementLogin.getBtnLogin()).isDisplayed();
    }
    @When("User input username")
    public void user_input_username() {
        wait.until(ExpectedConditions.elementToBeClickable(elementLogin.getTxtUsername())).sendKeys("Admin");
    }
    @And("User input password")
    public void user_input_password() {
        wait.until(ExpectedConditions.elementToBeClickable(elementLogin.getTxtPassword())).sendKeys("admin123");
    }
    @And("User click login")
    public void user_click_login() {
        wait.until(ExpectedConditions.elementToBeClickable(elementLogin.getBtnLogin())).click();
    }
    @Then("user redirect to dashboard page")
    public void user_redirect_to_dashboard_page() {
        wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index"));
    }
    @And("User click dropdown account")
    public void user_click_dropdown_account() {
        wait.until(ExpectedConditions.elementToBeClickable(elementLogin.getImgAccount())).click();
    }
    @And("User click logout")
    public void user_click_logout() {
        wait.until(ExpectedConditions.elementToBeClickable(elementLogin.getTxtLogout())).click();
    }
    @Then("User redirected to login page")
    public void user_redirected_to_login_page() {
        wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"));
    }
}
