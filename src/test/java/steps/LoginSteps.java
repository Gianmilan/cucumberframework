package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.openLoginPage();
    }

    @When("I enter username {string}")
    public void iEnterUsername(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("I should be redirected to the dashboard")
    public void iShouldBeRedirectedToTheDashboard() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeAnErrorMessage(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I enter password {string}")
    public void iEnterPassword(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I click the login button")
    public void iClickTheLoginButton() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I should see a welcome message {string}")
    public void iShouldSeeAWelcomeMessage(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I should remain on the login page")
    public void iShouldRemainOnTheLoginPage() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
