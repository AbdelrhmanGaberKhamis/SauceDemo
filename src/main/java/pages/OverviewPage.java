package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage extends PageBase{
    public OverviewPage(WebDriver driver) {
        super(driver);
    }

    private final By itemTotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By finishBtn= By.id("finish");



    public String getItemTotal() {
        return getText(itemTotalLabel);
    }

    public String getTax() {
        return getText(taxLabel);
    }

    public String getTotal() {
        return getText(totalLabel);
    }
    public void clickFinishBtn() {
        click(finishBtn);
    }



}
