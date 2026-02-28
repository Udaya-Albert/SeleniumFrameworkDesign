package udayaprojects.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import udayaprojects.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement inpCountry;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')]")
	WebElement selCountry;
	@FindBy(css=".action__submit")
	WebElement submit;
	@FindBy(css=".ta-results")
	WebElement countbox;

	
	By results = By.cssSelector(".ta-results");
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void selectCountry(String countryName)
	{
		Actions a = new Actions(driver);
		a.sendKeys(inpCountry,countryName).build().perform();
		waitForElementToAppear(results);
		selCountry.click();
		
		
	}
	public ConfirmationPage submitOrder()
	{
		//waitForElementToDisappear(countbox);
		waitForElementToBeClickable(submit);
		((JavascriptExecutor) driver)
        .executeScript("arguments[0].scrollIntoView(true);", submit);
		submit.click();
		ConfirmationPage confPage = new ConfirmationPage(driver);
		return confPage;
	}

}
