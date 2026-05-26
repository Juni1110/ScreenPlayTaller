package co.edu.udea.certification.automationExexcises.tasks;

import co.edu.udea.certification.automationExexcises.userinterfaces.ProductDetailPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class AddToCart implements Task {

    public static AddToCart currentProduct() {
        return Tasks.instrumented(AddToCart.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(ProductDetailPage.ADD_TO_CART),
            Click.on(ProductDetailPage.CONTINUE_SHOPPING)
        );
    }
}
