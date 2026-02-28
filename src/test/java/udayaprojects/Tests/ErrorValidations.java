package udayaprojects.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import junit.framework.Assert;
import udayaprojects.TestComponents.BaseTest;
import udayaprojects.pageobjects.CartPage;
import udayaprojects.pageobjects.ProductCatalogue;
import udayaprojects.TestComponents.Retry;
public class ErrorValidations extends BaseTest{
	 //login - landing page
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void logonErrorValidation() throws IOException
	{
	landingpage.loginApplication("invalid@gmail.com", "Myqa3@");
	//Assert.assertEquals("Incorrect email passowrd",landingpage.getErrorMessage());

}
	
	@Test
	public void productErrorValidation() throws IOException
	{
		String productName = "ZARA COAT 33";
	ProductCatalogue prodcatalogue = landingpage.loginApplication("udayaalbert@gmail.com", "Mytesting3@");
	List<WebElement> products = prodcatalogue.getProductList();
	prodcatalogue.addProductToCart(productName);
	
	//Go to Cart Page and if item matches go to checkout
	CartPage cartPage = prodcatalogue.goToCartPage();		
	Boolean match = cartPage.VerifyProductsDisplay(productName);
	Assert.assertFalse(match);

}
}
