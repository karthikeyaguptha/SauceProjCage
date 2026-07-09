package stepDefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginStepDef {

    LoginPage loginPage;
    HomePage homePage;

    @Given("User is on Saucedemo login page")
    public void user_is_on_saucedemo_login_page() {
        loginPage = new LoginPage();
        loginPage.openApplication(ConfigReader.getProperty("baseUrl"));
    }

    @When("User logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        loginPage.login("standard_user", "secret_sauce1");
    }

    @Then("User should land on home page")
    public void user_should_land_on_home_page() {
        homePage = new HomePage();
        Assert.assertTrue("Home page is not displayed",
                homePage.isHomePageDisplayed());
    }









}
