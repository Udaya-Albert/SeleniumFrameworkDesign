package udayaprojects.Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;
public class StandAloneTestbk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		String productName = "ZARA COAT 3";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        //login - landing page
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("udayaalbert@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Mytesting3@");
		driver.findElement(By.id("login")).click();
		//Finding PRoducts
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products =  driver.findElements(By.cssSelector(".mb-3"));
		//Filter desired product
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
		
		WebElement addButton = prod.findElement(By.cssSelector(".card-body button:last-of-type"));
		wait.until(ExpectedConditions.elementToBeClickable(addButton));
		//Click
		addButton.click();
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		//wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("[.cartSection h3]")));
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button[contains(@class,'ta-item')]")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		String confMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confMessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();

	}

}
