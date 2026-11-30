package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import rahulshettyacademy.AbstractComponents.CartPage;
import rahulshettyacademy.AbstractComponents.CheckoutPage;
import rahulshettyacademy.AbstractComponents.ConfirmationPage;
import rahulshettyacademy.AbstractComponents.OrderPage;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = "Purchase")
	public void submitOrder(HashMap<String, String> input) throws Exception {

		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.gotoCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}
	// To verify ZARA COAT 3is displaying in orgers page

	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderHistoryTest() {
		// ZARA COAT 3
		ProductCatalogue productCatalogue = landingPage.loginApplication("lakshmi01@gmail.com", "Lakshmi@0612");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));

	}

	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] { { "lakshmi01@gmail.com", "Lakshmi@0612", "ZARA COAT 3" },
//				{ "anshika@gmail.com", "anshika@000", "ADIDAS ORIGINAL" } };
//
//	}

//	HashMap<String, String> map = new HashMap<String, String>();
//	map.put("email", "lakshmi01@gmail.com");
//	map.put("password", "Lakshmi@0612");
//	map.put("product", "ZARA COAT 3");
//
//	HashMap<String, String> map1 = new HashMap<String, String>();
//	map1.put("email", "anshika@gmail.com");
//	map1.put("password", "anshika@000");
//	map1.put("product", "ADIDAS ORIGINAL");

}
