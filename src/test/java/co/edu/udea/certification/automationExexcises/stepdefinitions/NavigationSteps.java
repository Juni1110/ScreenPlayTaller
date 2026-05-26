package co.edu.udea.certification.automationExexcises.stepdefinitions;

import co.edu.udea.certification.automationExexcises.tasks.NavigateTo;
import co.edu.udea.certification.automationExexcises.utils.WaitTime;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class NavigationSteps {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cleanUp() {
        OnStage.drawTheCurtain();
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorCalled("user").wasAbleTo(NavigateTo.theLoginPage());
        WaitTime.putWaitTimeOf(1000);
    }

    @Given("the user is on the products page")
    public void theUserIsOnTheProductsPage() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorCalled("user").wasAbleTo(NavigateTo.theProductsPage());
        WaitTime.putWaitTimeOf(1000);
    }
}
