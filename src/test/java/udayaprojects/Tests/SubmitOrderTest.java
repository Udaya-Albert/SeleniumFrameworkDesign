package udayaprojects.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;
import udayaprojects.TestComponents.BaseTest;
import udayaprojects.pageobjects.CartPage;
import udayaprojects.pageobjects.CheckoutPage;
import udayaprojects.pageobjects.ConfirmationPage;
import udayaprojects.pageobjects.LandingPage;
import udayaprojects.pageobjects.OrdersPage;
import udayaprojects.pageobjects.ProductCatalogue;
public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData",groups="Purchase")
	public void submitOrder(HashMap<String,String> input) throws IOException
	{
		
		String countryName = "india";

        
        //login - landing page
		ProductCatalogue prodcatalogue = landingpage.loginApplication(input.get("email"),input.get("password"));
		
		//Finding PRoducts - Product Catalog & adding item to cart
		List<WebElement> products = prodcatalogue.getProductList();
		prodcatalogue.addProductToCart(input.get("product"));
		
		//Go to Cart Page and if item matches go to checkout
		CartPage cartPage = prodcatalogue.goToCartPage();		
		Boolean match = cartPage.VerifyProductsDisplay(input.get("product"));
		Assert.assertTrue(match);
		
		//Go to Checkout page select country and submit order
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confPage= checkoutPage.submitOrder();
		
		//Verify Confirmation message 
		String confMessage = confPage.CaptureConfMsg();
		Assert.assertTrue(confMessage.equalsIgnoreCase("Thankyou for the order."));
		}
	@Test(dependsOnMethods={"submitOrder"})
	public void orderHistoryTest()
	{
		//login - landing page
				ProductCatalogue prodcatalogue = landingpage.loginApplication("udayaalbert@gmail.com", "Mytesting3@");
				OrdersPage orderspage = prodcatalogue.goToOrdersPage();
				Assert.assertTrue(orderspage.VerifyOrderDisplay(productName));
				
	}
	
	@DataProvider
	public Object[][] getData()
	{
		HashMap<String,String> map = new HashMap<String,String>();
		map.put("email" , "udayaalbert@gmail.com");
		map.put("password", "Mytesting3@");
		map.put("product", "ZARA COAT 3");
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email" , "anshika@gmail.com");
		map1.put("password", "Iamking@000");
		map1.put("product", "ZARA COAT 3");
		
		return new Object [][] {{map},{map1}};
		//map.put("anshika@gmail.com","Iamking@000");
		
		//return new Object [][] {{map},{"anshika@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
	}

}
