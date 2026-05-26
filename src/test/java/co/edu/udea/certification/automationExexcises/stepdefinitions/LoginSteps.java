package co.edu.udea.certification.automationExexcises.stepdefinitions;

import co.edu.udea.certification.automationExexcises.questions.IsLoggedIn;
import co.edu.udea.certification.automationExexcises.tasks.Login;
import co.edu.udea.certification.automationExexcises.userinterfaces.LoginPage;
import co.edu.udea.certification.automationExexcises.utils.WaitTime;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class LoginSteps {

    @When("the user logs in with email {string} and password {string}")
    public void theUserLogsIn(String email, String password) {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            Login.withCredentials(email, password)
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @Then("the user should be authenticated")
    public void theUserShouldBeAuthenticated() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().should(
            seeThat("the user is authenticated", IsLoggedIn.onTheSite(), is(true))
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @Then("the error message {string} should be displayed")
    public void theErrorMessageShouldBeDisplayed(String expectedMessage) {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().should(
            seeThat("the error message",
                    Text.of(LoginPage.ERROR_MESSAGE), containsString(expectedMessage))
        );
        WaitTime.putWaitTimeOf(1000);
    }
}
