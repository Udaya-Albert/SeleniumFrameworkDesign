package udayaprojects.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import udayaprojects.pageobjects.CartPage;
import udayaprojects.pageobjects.OrdersPage;

public class AbstractComponent {
	
	private WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement goToCart;
	
	@FindBy(css="[routerlink='/dashboard/myorders']")
	WebElement orderHeader;
	
	By spin = By.cssSelector(".ngx-spinner-overlay");

	public void waitForElementToAppear(By findBy)
	{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

}
	public void waitForElementToDisappear(WebElement Ele)
	{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	wait.until(ExpectedConditions.invisibilityOf(Ele));

}
	public void waitForElementToBeInvisible(By findBy)
	{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));

}
	
	public void waitForElementToBeClickable(WebElement cli)
	{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(cli));

}
	public CartPage goToCartPage()
	{
	
		waitForElementToBeInvisible(spin);
		goToCart.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	public OrdersPage goToOrdersPage()
	{
		
		orderHeader.click();
		OrdersPage orderspage = new OrdersPage(driver);
		return orderspage;
	}
}
