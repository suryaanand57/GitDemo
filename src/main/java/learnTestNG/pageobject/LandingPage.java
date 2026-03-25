package learnTestNG.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import componentsBase.Reusable.ReusableComponents;

public class LandingPage extends ReusableComponents{
	
	WebDriver driver;
	 public LandingPage(WebDriver driver) {
		 //CONSTRUCTOR IS CREATED - THIS WILL BE EXECUTED FIRST IN A CLASS
		 super(driver);
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	 }
	 
	 //PAGE FACTORY
	 @FindBy(id = "userEmail")
	 WebElement user;
	 
	 @FindBy(id = "userPassword")
	 WebElement password;
	 
	 @FindBy(id = "login")
	 WebElement submit;
	 
	 @FindBy(css = "[class*='flyInOut']")
	 WebElement errorMessage;
	 
	 public ProductCatalogue loginPage(String email, String pswd) {
		 user.sendKeys(email);
		 password.sendKeys(pswd);
		 submit.click();
		 // AS IT WILL OPEN PRODUCT CATALOGUE PAGE - LET'S CALL THE OBJECT CREATION HERE
		 ProductCatalogue prodcatalogue = new ProductCatalogue(driver);
		 return prodcatalogue;
	 }
	 
	 public String getErrorMessage() {
		 waitForWebElementToAppear(errorMessage);
		 return errorMessage.getText();
	 }
	 
	 public void goToURL() {
		 driver.get("https://rahulshettyacademy.com/client/");
	 }
	 

}
