package udayaprojects.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import udayaprojects.TestComponents.BaseTest;
import udayaprojects.pageobjects.CartPage;
import udayaprojects.pageobjects.CheckoutPage;
import udayaprojects.pageobjects.ConfirmationPage;
import udayaprojects.pageobjects.LandingPage;
import udayaprojects.pageobjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest {
	
	public LandingPage landingpage;
	public ProductCatalogue prodcatalogue;
	public CartPage cartPage;
	public ConfirmationPage confPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingpage = launchApplication();
	}

	@Given("^Logged in with username (.+) and (.+)$")
	public void logged_in_username_and_passoword(String username, String password)
	{
		 prodcatalogue = landingpage.loginApplication(username,password);
	}
	
	@When("^I add the (.+) to cart$")
	public void add_item_to_cart(String productName)
	{
		List<WebElement> products = prodcatalogue.getProductList();
		prodcatalogue.addProductToCart(productName);
		
	}
	@When("^checkout (.+) and submit the order$")
	public void checkout_and_submit_order(String productName)
	{
		cartPage = prodcatalogue.goToCartPage();
		Boolean match = cartPage.VerifyProductsDisplay(productName);
		Assert.assertTrue(match);

		//Go to Checkout page select country and submit order
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		confPage= checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string)
	{
		String confMessage = confPage.CaptureConfMsg();
		Assert.assertTrue(confMessage.equalsIgnoreCase(string));
	}
		 
	
}
