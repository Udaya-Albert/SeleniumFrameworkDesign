package udayaprojects.Tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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
public class SubmitOrderTestJson extends BaseTest {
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
	public Object[][] getData() throws IOException
	{
		String filePath = System.getProperty("user.dir") +
	            "/src/test/java/udayaprojects/data/PurchaseOrder.json";

	    List<HashMap<String, String>> data =
	    		getJsonDataToMap(filePath);

	    return new Object[][] {{data.get(0)}, {data.get(1)}};
		//map.put("anshika@gmail.com","Iamking@000");
		
		//return new Object [][] {{map},{"anshika@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
	}
	

}
