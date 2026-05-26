package co.edu.udea.certification.automationExexcises.questions;

import co.edu.udea.certification.automationExexcises.userinterfaces.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class IsLoggedIn implements Question<Boolean> {

    public static IsLoggedIn onTheSite() {
        return new IsLoggedIn();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(HomePage.LOGGED_IN_INDICATOR).answeredBy(actor);
    }
}
