package co.edu.udea.certification.automationExexcises.stepdefinitions;

import co.edu.udea.certification.automationExexcises.tasks.Login;
import co.edu.udea.certification.automationExexcises.tasks.NavigateTo;
import co.edu.udea.certification.automationExexcises.tasks.Register;
import co.edu.udea.certification.automationExexcises.userinterfaces.HomePage;
import co.edu.udea.certification.automationExexcises.utils.WaitTime;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;

public class RegisterSteps {

    private static String lastRegisteredEmail;
    private static String lastRegisteredPassword;

    @When("the user registers with name {string} and password {string}")
    public void theUserRegisters(String name, String password) {
        WaitTime.putWaitTimeOf(1000);
        lastRegisteredEmail = "auto_" + System.currentTimeMillis() + "@test.com";
        lastRegisteredPassword = password;
        OnStage.theActorInTheSpotlight().attemptsTo(
            Register.withDetails(name, lastRegisteredEmail, password)
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @When("the user logs out")
    public void theUserLogsOut() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            Click.on(HomePage.LOGOUT_BUTTON)
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @When("the user logs in with the registered account")
    public void theUserLogsInWithTheRegisteredAccount() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            NavigateTo.theLoginPage(),
            Login.withCredentials(lastRegisteredEmail, lastRegisteredPassword)
        );
        WaitTime.putWaitTimeOf(1000);
    }
}
