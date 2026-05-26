package co.edu.udea.certification.automationExexcises.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ProductsPage {
    private ProductsPage() {}

    public static final Target SEARCH_INPUT = Target.the("product search input")
            .locatedBy("//input[@id='search_product']");

    public static final Target SEARCH_BUTTON = Target.the("search submit button")
            .locatedBy("//button[@id='submit_search']");

    public static final Target PRODUCT_NAMES = Target.the("product name headings")
            .locatedBy("//div[contains(@class,'productinfo')]//h2");

    public static final Target PRODUCT_CARDS = Target.the("product cards")
            .locatedBy("//div[contains(@class,'product-image-wrapper')]");

    public static Target viewProductLink(int index) {
        return Target.the("view product link #" + index)
                .locatedBy(String.format("(//a[contains(@href,'/product_details/')])[%d]", index));
    }
}
