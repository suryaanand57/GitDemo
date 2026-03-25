package learnTestNG.pageobject;

import java.util.List;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import componentsBase.Reusable.ReusableComponents;

public class OrderPage extends ReusableComponents {
	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		}
	
	//PAGE FACTORY
	@FindBy(css = "tr td:nth-child(2)")
	List<WebElement> productNames;
	
	
	
	public boolean VerifyOrderDisplay(String productname) {
		waitForAllElementsToAppear(productNames);
		boolean match = productNames.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productname));
		return match;
	}
	

}
