package co.edu.udea.certification.automationExexcises.stepdefinitions;

import co.edu.udea.certification.automationExexcises.questions.CountOf;
import co.edu.udea.certification.automationExexcises.tasks.AddToCart;
import co.edu.udea.certification.automationExexcises.tasks.NavigateTo;
import co.edu.udea.certification.automationExexcises.userinterfaces.CartPage;
import co.edu.udea.certification.automationExexcises.userinterfaces.ProductsPage;
import co.edu.udea.certification.automationExexcises.utils.WaitTime;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class CartSteps {

    @When("the user views the details of product number {int}")
    public void theUserViewsTheDetailsOfProductNumber(int index) {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            Click.on(ProductsPage.viewProductLink(index))
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @When("the user adds the product to the cart")
    public void theUserAddsTheProductToTheCart() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            AddToCart.currentProduct()
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @When("the user navigates to the cart")
    public void theUserNavigatesToTheCart() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            NavigateTo.theCartPage()
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @When("the user goes back to the products page")
    public void theUserGoesBackToTheProductsPage() {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            NavigateTo.theProductsPage()
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @Then("the cart should contain {int} product")
    public void theCartShouldContainOneProduct(int expectedCount) {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().should(
            seeThat("the number of products in the cart",
                    CountOf.elementsMatching(CartPage.PRODUCT_ROWS),
                    is(expectedCount))
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @Then("the cart should contain {int} products")
    public void theCartShouldContainProducts(int expectedCount) {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().should(
            seeThat("the number of products in the cart",
                    CountOf.elementsMatching(CartPage.PRODUCT_ROWS),
                    is(expectedCount))
        );
        WaitTime.putWaitTimeOf(1000);
    }
}
