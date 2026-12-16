package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends PageBase{
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    private final By checkoutCompleteMessage = By.cssSelector("[data-test='complete-header']");

    public String getCheckoutCompleteMessage() {
        return getText(checkoutCompleteMessage);
    }
}
