package co.edu.udea.certification.automationExexcises.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {
    private HomePage() {}

    public static final Target LOGGED_IN_INDICATOR = Target.the("logout nav link (confirms login)")
            .locatedBy("//a[@href='/logout']");

    public static final Target LOGOUT_BUTTON = Target.the("logout button")
            .locatedBy("//a[@href='/logout']");

    public static final Target NAVBAR_LOGIN = Target.the("login/signup nav link")
            .locatedBy("//a[@href='/login']");

    public static final Target NAVBAR_PRODUCTS = Target.the("products nav link")
            .locatedBy("//a[@href='/products']");

    public static final Target NAVBAR_CART = Target.the("cart nav link")
            .locatedBy("//a[@href='/view_cart']");
}
