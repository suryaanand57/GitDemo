package learnTestNG.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import componentsBase.Reusable.ReusableComponents;

public class ProductCatalogue extends ReusableComponents{
	
	WebDriver driver;
	 public ProductCatalogue(WebDriver driver) {
		 //CONSTRUCTOR IS CREATED - THIS WILL BE EXECUTED FIRST IN A CLASS
		 super(driver);
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	 }
	 
	 //PAGE FACTORY
	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	@FindBy(css = ".ng-animating")
	WebElement loadingImage;
	
	By productsBy = By.cssSelector(".mb-3");
	By toastMessage = By.cssSelector("#toast-container");
	
	public List<WebElement> productsList() {
		waitElementToAppear(productsBy);
		return products;
		
	}
	
	public WebElement getProductName(String productName) {
		WebElement prod = productsList().stream().
		filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	// FROM THE ABOVE METHOD PRODUCT IS TAKEN BY CALLING THE METHOD
	public void addProductToCart(String productName) {
		WebElement prod = getProductName(productName);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		waitElementToAppear(toastMessage);
		waitForElementToDisappear(loadingImage);
	}

	
	

}
