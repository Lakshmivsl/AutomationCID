package rahulshettyacademy.tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.AbstractComponents.CartPage;
import rahulshettyacademy.AbstractComponents.CheckoutPage;
import rahulshettyacademy.AbstractComponents.ConfirmationPage;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidations extends BaseTest {

	@Test(groups = { "ErrorHandling" }, retryAnalyzer = Retry.class)
	public void LoginErrorValidation() throws Exception {

		String productName = "ZARA COAT 3";
		landingPage.loginApplication("ameenabhanu@gmail.com", "ameena@00");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}

//	"lakshmi01@gmail.com", "Lakshmi0612"
	@Test
	public void ProductErrorValidation() throws Exception {

		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("lakshmi01@gmail.com", "Lakshmi@0612");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);

	}

}
