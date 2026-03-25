package componentsBase.Reusable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import learnTestNG.pageobject.CartPage;
import learnTestNG.pageobject.OrderPage;

public class ReusableComponents {
	
	public WebDriver driver;
	public ReusableComponents(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "[routerlink*= 'cart']")
	 WebElement cartPage;
	
	@FindBy(css = "[routerlink*= 'myorders']")
	 WebElement OrdersHeader;


	public void waitElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
	}
	
	public void waitForWebElementToAppear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(ele));
		
	}
	
	public void waitForElementToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	public void waitForAllElementsToAppear(List<WebElement> productNames) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
	}
	
	public CartPage goToCartPage() throws InterruptedException {
		Thread.sleep(3000);
		cartPage.click();
		CartPage cartpage = new CartPage(driver);
		return cartpage;
	}
	// AS "ORDERS" BUTTON IS IN HEADER LEVEL - ITS METHOD IS ADDED IN REUSABLE CLASS
	public OrderPage goToOrdersPage() {
		OrdersHeader.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;
	}
	
	

}
