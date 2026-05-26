package co.edu.udea.certification.automationExexcises.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class SignupPage {
    private SignupPage() {}

    public static final Target TITLE_MR = Target.the("radio título Sr.")
            .locatedBy("//input[@id='id_gender1']");

    public static final Target PASSWORD = Target.the("campo contraseña")
            .locatedBy("//input[@data-qa='password']");

    public static final Target BIRTH_DAY = Target.the("dropdown día de nacimiento")
            .locatedBy("//select[@data-qa='days']");

    public static final Target BIRTH_MONTH = Target.the("dropdown mes de nacimiento")
            .locatedBy("//select[@data-qa='months']");

    public static final Target BIRTH_YEAR = Target.the("dropdown año de nacimiento")
            .locatedBy("//select[@data-qa='years']");

    public static final Target FIRST_NAME = Target.the("campo nombre")
            .locatedBy("//input[@data-qa='first_name']");

    public static final Target LAST_NAME = Target.the("campo apellido")
            .locatedBy("//input[@data-qa='last_name']");

    public static final Target ADDRESS = Target.the("campo dirección")
            .locatedBy("//input[@data-qa='address']");

    public static final Target COUNTRY = Target.the("dropdown país")
            .locatedBy("//select[@data-qa='country']");

    public static final Target STATE = Target.the("campo estado/departamento")
            .locatedBy("//input[@data-qa='state']");

    public static final Target CITY = Target.the("campo ciudad")
            .locatedBy("//input[@data-qa='city']");

    public static final Target ZIPCODE = Target.the("campo código postal")
            .locatedBy("//input[@data-qa='zipcode']");

    public static final Target MOBILE = Target.the("campo teléfono móvil")
            .locatedBy("//input[@data-qa='mobile_number']");

    public static final Target CREATE_ACCOUNT_BUTTON = Target.the("botón crear cuenta")
            .locatedBy("//button[@data-qa='create-account']");

    public static final Target CONTINUE_BUTTON = Target.the("botón continuar tras crear cuenta")
            .locatedBy("//a[@data-qa='continue-button']");
}
