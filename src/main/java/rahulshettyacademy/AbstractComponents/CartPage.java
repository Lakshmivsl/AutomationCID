package rahulshettyacademy.AbstractComponents;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {
	WebDriver driver;

	@FindBy(css = ".totalRow button")
	WebElement checkoutEle;

	@FindBy(css = ".ng-animating")
	WebElement spinner;

	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProducts;

	By toastMessage = By.cssSelector("#toast-container");

	public CartPage(WebDriver driver) {
		super(driver);
		// initialization
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public Boolean verifyProductDisplay(String productName) {

		Boolean match = cartProducts.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		return match;
	}

	public CheckoutPage gotoCheckout() {
//		waitForElementToAppear(toastMessage);
//		waitForElementToDisappear(spinner);
//		checkoutEle.click();
		// Scroll into view and JS click for safety
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", checkoutEle);
		js.executeScript("arguments[0].click();", checkoutEle);
		return new CheckoutPage(driver);
	}

}
