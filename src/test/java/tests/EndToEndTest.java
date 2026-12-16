package tests;

import data.Product;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class EndToEndTest extends TestBase {
    @Test(priority = 0)
    public void endToEnd() {
        SoftAssert softAssert = new SoftAssert();


        loginPage.login("standard_user", "secret_sauce");
        String jacketNameFromProductsPage = productsPage.getProductName(Product.SAUCE_LABS_FLEECE_JACKET);
        String jacketPriceFromProductsPage = productsPage.getProductPrice(jacketNameFromProductsPage);
        productsPage.addProductToCart(jacketNameFromProductsPage);

        String onesieNameFromProductsPage = productsPage.getProductName(Product.SAUCE_LABS_ONESIE);
        productsPage.openProductDetails(onesieNameFromProductsPage);
        String onesieNameFromProductDetailsPage = productDetailsPage.getProductNameFromDetailsPage();
        String onesiePriceFromProductDetailsPage = productDetailsPage.getProductPriceFromDetailsPage();
        Assert.assertEquals(onesieNameFromProductDetailsPage, onesieNameFromProductsPage, "Onesie name on the details page is different from the products page");
        productDetailsPage.clickOnAddToCartBtn();

        String cartCounter = productDetailsPage.getCartCounter();
        Assert.assertEquals(cartCounter, "2", "Cart Count should show 2 products");

        productDetailsPage.goToCart();


        String jacketNameInCart = cartPage.getProductName(Product.SAUCE_LABS_FLEECE_JACKET);
        String jacketPriceInCart = cartPage.getProductPrice(jacketNameInCart);
        String onesieNameInCart = cartPage.getProductName(Product.SAUCE_LABS_ONESIE);
        String onesiePriceInCart = cartPage.getProductPrice(onesieNameInCart);

        Assert.assertEquals(jacketNameInCart, jacketNameFromProductsPage, "Jacket name in the cart is different from the products page");
        Assert.assertEquals(jacketPriceInCart, jacketPriceFromProductsPage, "Jacket price in the cart is different from the products page");
        Assert.assertEquals(onesieNameInCart, onesieNameFromProductDetailsPage, "Onesie name in the cart is different from the details page");
        Assert.assertEquals(onesiePriceInCart, onesiePriceFromProductDetailsPage, "Onesie price in the cart is different from the details page");


        cartPage.proceedToCheckout();
        String firstName= userApi.getFirstName();
        String lastName= userApi.getLastName();
        String postalCode= userApi.getZipCode();
        yourInformationPage.fillUserInfo(firstName, lastName, postalCode);
        yourInformationPage.clickContinueBtn();

        String jacketNameInOverview = overviewPage.getProductName(Product.SAUCE_LABS_FLEECE_JACKET);
        String jacketPriceInOverview = overviewPage.getProductPrice(jacketNameInOverview);
        String onesieNameInOverview = overviewPage.getProductName(Product.SAUCE_LABS_ONESIE);
        String onesiePriceInOverview = overviewPage.getProductPrice(onesieNameInOverview);

        Assert.assertEquals(jacketNameInOverview, jacketNameFromProductsPage, "Jacket name in the overview is different from the products page");
        Assert.assertEquals(jacketPriceInOverview, jacketPriceFromProductsPage, "Jacket price in the overview is different from the products page");
        Assert.assertEquals(onesieNameInOverview, onesieNameFromProductDetailsPage, "Onesie name in the overview is different from the details page");
        Assert.assertEquals(onesiePriceInOverview, onesiePriceFromProductDetailsPage, "Onesie price in the overview is different from the details page");

        String itemTotalText= overviewPage.getItemTotal();
        softAssert.assertEquals(itemTotalText, "Item total: $57.98", "The Item total price is not correct");
        softAssert.assertEquals(overviewPage.getTax(), "Tax: $4.64", "The Tax price is not correct");
        softAssert.assertEquals(overviewPage.getTotal(), "Total: $62.62", "The Total price is not correct");
        overviewPage.clickFinishBtn();
        String completeSuccessMessage = checkoutCompletePage.getCheckoutCompleteMessage();
        softAssert.assertEquals(completeSuccessMessage, "Thank you for your order!", "The complete message is not correct");
        softAssert.assertAll();
    }
}