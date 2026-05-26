package co.edu.udea.certification.automationExexcises.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ProductDetailPage {
    private ProductDetailPage() {}

    public static final Target ADD_TO_CART = Target.the("add to cart button")
            .locatedBy("//button[contains(@class,'cart')]");

    public static final Target CONTINUE_SHOPPING = Target.the("continue shopping button in modal")
            .locatedBy("//button[@data-dismiss='modal']");

    public static final Target VIEW_CART_IN_MODAL = Target.the("view cart link in modal")
            .locatedBy("//a[contains(@class,'btn-success') and contains(@class,'close-modal')]");

    public static final Target PRODUCT_NAME = Target.the("product name on detail page")
            .locatedBy("//div[contains(@class,'product-information')]//h2");
}
