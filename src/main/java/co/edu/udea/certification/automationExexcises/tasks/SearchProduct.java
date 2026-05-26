package co.edu.udea.certification.automationExexcises.tasks;

import co.edu.udea.certification.automationExexcises.userinterfaces.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class SearchProduct implements Task {

    private final String productName;

    public SearchProduct(String productName) {
        this.productName = productName;
    }

    public static SearchProduct named(String productName) {
        return Tasks.instrumented(SearchProduct.class, productName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Enter.theValue(productName).into(ProductsPage.SEARCH_INPUT),
            Click.on(ProductsPage.SEARCH_BUTTON)
        );
    }
}
