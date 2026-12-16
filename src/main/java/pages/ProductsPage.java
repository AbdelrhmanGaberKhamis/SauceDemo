package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends PageBase {
    public ProductsPage(WebDriver driver) {
        super(driver);
    }


    public void addProductToCart(String productName) {
        click(addToCartButtonOf(productName));
    }

    public void openProductDetails(String productName) {
        click(By.linkText(productName));
    }


    private By addToCartButtonOf(String productName) {
        return By.id("add-to-cart-" + productName.toLowerCase().replace(" ", "-"));
    }


}
