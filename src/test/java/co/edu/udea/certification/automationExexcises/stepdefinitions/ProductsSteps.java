package co.edu.udea.certification.automationExexcises.stepdefinitions;

import co.edu.udea.certification.automationExexcises.questions.CountOf;
import co.edu.udea.certification.automationExexcises.tasks.SearchProduct;
import co.edu.udea.certification.automationExexcises.userinterfaces.ProductsPage;
import co.edu.udea.certification.automationExexcises.utils.WaitTime;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;

public class ProductsSteps {

    @When("the user searches for the product {string}")
    public void theUserSearchesForTheProduct(String productName) {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().attemptsTo(
            SearchProduct.named(productName)
        );
        WaitTime.putWaitTimeOf(1000);
    }

    @Then("at least {int} product should be found")
    public void atLeastNProductsShouldBeFound(int minCount) {
        WaitTime.putWaitTimeOf(1000);
        OnStage.theActorInTheSpotlight().should(
            seeThat("the number of products found",
                    CountOf.elementsMatching(ProductsPage.PRODUCT_NAMES),
                    greaterThanOrEqualTo(minCount))
        );
        WaitTime.putWaitTimeOf(1000);
    }
}
