package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends PageBase {
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    private final By addToCartBtn = By.id("add-to-cart");
    private final By productName = By.cssSelector("[data-test='inventory-item-name']");
    private final By productPrice = By.cssSelector("[data-test='inventory-item-price']");

    public void clickOnAddToCartBtn() {
        click(addToCartBtn);
    }

    public String getProductNameFromDetailsPage() {
        return getText(productName);
    }

    public String getProductPriceFromDetailsPage() {
        return getText(productPrice);
    }

}
