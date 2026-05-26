package co.edu.udea.certification.automationExexcises.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Open;

public class NavigateTo {
    private NavigateTo() {}

    public static Performable theHomePage() {
        return Open.browserOn().thePageNamed("pages.automationExercisesUrl");
    }

    public static Performable theLoginPage() {
        return Open.url("https://automationexercise.com/login");
    }

    public static Performable theProductsPage() {
        return Open.url("https://automationexercise.com/products");
    }

    public static Performable theCartPage() {
        return Open.url("https://automationexercise.com/view_cart");
    }
}
