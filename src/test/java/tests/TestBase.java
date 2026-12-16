package tests;


import api.UserApi;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;

public class TestBase {
    protected WebDriver chromeDriver;
    protected static final String BASE_URL = "https://www.saucedemo.com/";
    protected LoginPage loginPage;
    protected ProductsPage productsPage;
    protected ProductDetailsPage productDetailsPage;
    protected CartPage cartPage;
    protected YourInformationPage yourInformationPage;
    protected UserApi userApi;
    protected OverviewPage overviewPage;
    protected CheckoutCompletePage checkoutCompletePage;

    @BeforeMethod
    public void setUp() {
        chromeDriver = new ChromeDriver(); // initiate
        chromeDriver.manage().window().maximize();
        chromeDriver.get(BASE_URL);
        loginPage = new LoginPage(chromeDriver);
        productsPage = new ProductsPage(chromeDriver);
        productDetailsPage = new ProductDetailsPage(chromeDriver);
        cartPage = new CartPage(chromeDriver);
        yourInformationPage = new YourInformationPage(chromeDriver);

        userApi = new UserApi();
        overviewPage=new OverviewPage(chromeDriver);
        checkoutCompletePage=new CheckoutCompletePage(chromeDriver);

    }

    @AfterMethod
    public void tearDown() {
        if (chromeDriver != null) {
            chromeDriver.quit();
        }
    }
}
