package co.edu.udea.certification.automationExexcises.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {
    private CartPage() {}

    public static final Target PRODUCT_ROWS = Target.the("product rows in cart table")
            .locatedBy("//table[@id='cart_info_table']//tbody//tr");

    public static final Target PRODUCT_NAMES = Target.the("product names in cart")
            .locatedBy("//div[contains(@class,'cart_description')]//h4//a");

    public static final Target PROCEED_TO_CHECKOUT = Target.the("proceed to checkout button")
            .locatedBy("//a[contains(@class,'check_out')]");

    public static final Target EMPTY_CART_MESSAGE = Target.the("empty cart message")
            .locatedBy("//div[@id='empty_cart']//p");

    public static final Target REMOVE_PRODUCT = Target.the("remove product button")
            .locatedBy("//a[contains(@class,'cart_quantity_delete')]");
}
