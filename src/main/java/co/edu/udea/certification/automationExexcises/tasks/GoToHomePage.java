package co.edu.udea.certification.automationExexcises.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;

public class GoToHomePage implements Task {

    private static final String URL = "https://automationexercise.com";

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(URL)
        );
    }

    public static GoToHomePage open() {
        return new GoToHomePage();
    }
}
