package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends PageBase{
    public CartPage(WebDriver driver) {
        super(driver);
    }
    private final By checkoutBtn=By.id("checkout");



    public void proceedToCheckout() {
        click(checkoutBtn);
    }


}
