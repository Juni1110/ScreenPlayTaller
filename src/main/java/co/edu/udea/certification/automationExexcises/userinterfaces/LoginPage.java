package co.edu.udea.certification.automationExexcises.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {
    private LoginPage() {}

    public static final Target EMAIL_INPUT = Target.the("login email field")
            .locatedBy("//input[@data-qa='login-email']");

    public static final Target PASSWORD_INPUT = Target.the("login password field")
            .locatedBy("//input[@data-qa='login-password']");

    public static final Target LOGIN_BUTTON = Target.the("login submit button")
            .locatedBy("//button[@data-qa='login-button']");

    public static final Target ERROR_MESSAGE = Target.the("login error message")
            .locatedBy("//p[contains(@style,'color: red')]");

    public static final Target SIGNUP_NAME = Target.the("signup name field")
            .locatedBy("//input[@data-qa='signup-name']");

    public static final Target SIGNUP_EMAIL = Target.the("signup email field")
            .locatedBy("//input[@data-qa='signup-email']");

    public static final Target SIGNUP_BUTTON = Target.the("signup submit button")
            .locatedBy("//button[@data-qa='signup-button']");
}
