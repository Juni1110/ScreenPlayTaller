package co.edu.udea.certification.automationExexcises.tasks;

import co.edu.udea.certification.automationExexcises.userinterfaces.LoginPage;
import co.edu.udea.certification.automationExexcises.userinterfaces.SignupPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

public class Register implements Task {

    private final String name;
    private final String email;
    private final String password;

    public Register(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public static Register withDetails(String name, String email, String password) {
        return Tasks.instrumented(Register.class, name, email, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            // Paso 1: formulario de signup en la página de login
            Enter.theValue(name).into(LoginPage.SIGNUP_NAME),
            Enter.theValue(email).into(LoginPage.SIGNUP_EMAIL),
            Click.on(LoginPage.SIGNUP_BUTTON),

            // Paso 2: formulario de datos de la cuenta en /signup
            Click.on(SignupPage.TITLE_MR),
            Enter.theValue(password).into(SignupPage.PASSWORD),
            SelectFromOptions.byValue("1").from(SignupPage.BIRTH_DAY),
            SelectFromOptions.byValue("1").from(SignupPage.BIRTH_MONTH),
            SelectFromOptions.byValue("1990").from(SignupPage.BIRTH_YEAR),
            Enter.theValue(name).into(SignupPage.FIRST_NAME),
            Enter.theValue("Tester").into(SignupPage.LAST_NAME),
            Enter.theValue("123 Test Street").into(SignupPage.ADDRESS),
            SelectFromOptions.byValue("India").from(SignupPage.COUNTRY),
            Enter.theValue("Test State").into(SignupPage.STATE),
            Enter.theValue("Test City").into(SignupPage.CITY),
            Enter.theValue("12345").into(SignupPage.ZIPCODE),
            Enter.theValue("1234567890").into(SignupPage.MOBILE),
            Click.on(SignupPage.CREATE_ACCOUNT_BUTTON),

            // Paso 3: página "Account Created!" → continuar al inicio
            Click.on(SignupPage.CONTINUE_BUTTON)
        );
    }
}
