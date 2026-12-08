package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import static Actions.Action.navigate;
import static Actions.Action.sendKey;
import static Actions.Action.click;
import static Actions.Action.isDisplayed;
import static Util.DataKeys.PASSWORD;
import static Util.DataKeys.USERNAME;
import static Util.HighlightElement.highlightElement;
import static Util.ScenarioContext.getData;
import static Util.ScenarioContext.saveData;
import static Util.WaitUntil.waitUntil;

public class Login extends AbstractStepDef {
    @Given("user insert username {string}")
    public void userInsertUsername(String name) throws InterruptedException {
        navigate(loginPageUrl, driver);
        waitUntil(3);
        sendKey(loginPage.getUsernameField(), name);
        saveData(USERNAME, name);
    }

    @And("user insert password {string}")
    public void userInsertPassword(String password) throws InterruptedException {
        sendKey(loginPage.getPasswordField(), password);
        isDisplayed(loginPage.getLoginLogo());
        waitUntil(3);
        saveData(PASSWORD, password);
    }

    @When("user clicks on Login button")
    public void userClicksOnLoginButton() {
        click(loginPage.getSubmitButton(), 1);
    }

    @Then("user is redirect to homepage")
    public void userIsRedirectToHomepage() {
        waitUntil(3);
        highlightElement(homePage.getDashboardSign());
        waitUntil(3);
        Assert.assertEquals("Dashboard", homePage.getDashboardSign().getText());
    }

    @And("user clicks on LogOut button")
    public void userClickOnLogOutButton() {
        click(homePage.getUserMeniu(), 1);
        highlightElement(homePage.getLogOutButton());
        waitUntil(5);
        click(homePage.getLogOutButton(), 1);
    }

    @And("insert username")
    public void insertUsername() {
        waitUntil(3);
        sendKey(loginPage.getUsernameField(), getData(USERNAME).toString());
    }

    @And("insert password")
    public void insertPassword() {
        waitUntil(3);
        sendKey(loginPage.getPasswordField(), getData(PASSWORD).toString());
    }

    @Then("user have an error message")
    public void userHaveAnErrorMessage() {
        waitUntil(1);
        highlightElement(loginPage.getInvalidCredentials());
        waitUntil(1);
        Assert.assertEquals("Invalid credentials", loginPage.getInvalidCredentials().getText());
    }
}
