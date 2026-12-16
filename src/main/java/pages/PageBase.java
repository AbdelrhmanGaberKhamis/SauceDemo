package pages;

import data.Product;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageBase {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    private final By cartCounter = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartBtn=By.cssSelector("[data-test='shopping-cart-link']");

    public PageBase(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }


    public String getCartCounter() {
        return getText(cartCounter);
    }
    public void goToCart() {
        click(cartBtn);
    }


    public String getProductPrice(String productName) {
        return getText(By.xpath("//div[text()='" + productName + "']/following::div[@data-test='inventory-item-price'][1]"));
    }
    public String getProductName(Product product) {
        return getText(By.id("item_" + product.getId() + "_title_link"));
    }
    protected By productTitleLinkOf(Product product) {
        return By.id("item_" + product.getId() + "_title_link");
    }
}
