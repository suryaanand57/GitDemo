package learnTestNG.tests;

import java.beans.PropertyChangeListener;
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
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.TestComponents.BaseTest;
import base.TestComponents.Retry;
import io.github.bonigarcia.wdm.WebDriverManager;
import learnTestNG.pageobject.CartPage;
import learnTestNG.pageobject.CheckOutPage;
import learnTestNG.pageobject.LandingPage;
import learnTestNG.pageobject.OrderPage;
import learnTestNG.pageobject.ProductCatalogue;
import learnTestNG.pageobject.ConfirmationPage;

public class SubmitOrderTest extends BaseTest{
	String productname = "ZARA COAT 3";
	
	
	@Test(dataProvider = "getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {
		
		String countryName = "India";
		
		// BELOW 4 LINE CODES ARE MOVED TO BASE TEST ********** SO COMMENTED
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
//		driver.findElement(By.id("userEmail")).sendKeys("qasurya@gmail.com");
//		driver.findElement(By.id("userPassword")).sendKeys("Qwerty123$");
//		driver.findElement(By.id("login")).click();
		
		// BELOW CODE IS MOVED TO BASETEST AS THIS IS LAUCHING APP GOING TO BE FIRST STEP OF ANY TESTCASE
//	    LandingPage landingpage = new LandingPage(driver);
//	    landingpage.goToURL();
	    
	    // OBJECT IS CREATED IN LandingPage.java CLASS
		// below is removed because it will be basetest.java
		//LandingPage landingpage = launchApplication();
	    ProductCatalogue prodcatalogue = landingpage.loginPage(input.get("email"), input.get("password"));
	    
	    
	    //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
//      List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	    
	    // *********REMOVE BELOW OBJECT CREATION STEP AS IT IS ALREADY MENTIONED IN LandingPage.java CLASS*****************
	   // ProductCatalogue pc = new ProductCatalogue(driver);
	    prodcatalogue.productsList();
		
		//USING JAVA STREAM AND LAMBDA FUNCTION INSTEAD OF FOR LOOP
//		WebElement prod = products.stream().
//		filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
//		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
	 // TOAST MESSAGE DISPLAYING AND DISAPPEARING
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//		// LOADING NOTIFICATION DISPLAYS AND DISAPPEARING
//		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	    prodcatalogue.addProductToCart(input.get("item"));
		
//		driver.findElement(By.cssSelector("[routerlink*= 'cart']")).click();
	    CartPage cartpage = prodcatalogue.goToCartPage();
		
	    
		//List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
	    cartpage.listOfCartProducts();
		
//		boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));	
	    boolean match = cartpage.verifyItemMatch(input.get("item"));
	    Assert.assertTrue(match);
//		driver.findElement(By.cssSelector(".totalRow button")).click();
	    
	    // ********IN goToCheckout() method - checkOutpage OBJECT IS CREATED SO THAT'S HOW IT IS CONNECTED ************
	    //cartpage.goToCheckout();
	    CheckOutPage checkOutpage = cartpage.goToCheckout();
		
//		Actions a = new Actions(driver);
//		a.sendKeys(driver.findElement(By.cssSelector("[placeholder ='Select Country']")), "india").build().perform();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//		// SELECTING VALUE FROM DROPDOWN
//		driver.findElement(By.cssSelector(".ta-item:last-of-type")).click();
//		// CLICK PLACE ORDER BUTTON
//		driver.findElement(By.cssSelector(".action__submit")).click();
	    
	    checkOutpage.selectCountry(countryName);
	    ConfirmationPage confirmPage = checkOutpage.submitOrder();
	  // THANKYOU MESSAGE
		String message = confirmPage.getConfirmationMessage();
		Assert.assertTrue(message.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	
	// **********If this tc might be failed/flaky then we need to add retryAnalyzer otherwise it won't be rerun **********
	@Test(dependsOnMethods = {"submitOrder"}, retryAnalyzer = Retry.class)
	public void OrderHistoryTest() {
		ProductCatalogue prodcatalogue = landingpage.loginPage("qasurya@gmail.com", "Qwerty123$");
		OrderPage orderpage = prodcatalogue.goToOrdersPage();
		orderpage.VerifyOrderDisplay(productname);
		Assert.assertTrue(orderpage.VerifyOrderDisplay(productname)); 
	}
	
//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] {{"qasurya@gmail.com","Qwerty123$", "ZARA COAT 3"}, {"qasurya1@gmail.com","Qwerty123$", "ADIDAS ORIGINAL"}};
//	}
	
	
	// USING HASHMAP TO STORE INPUT DATA instead of above
//	@DataProvider
//	public Object[][] getData() {
//		
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "qasurya@gmail.com");
//		map.put("password", "Qwerty123$");
//		map.put("item", "ZARA COAT 3");
//		
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "qasurya1@gmail.com");
//		map1.put("password", "Qwerty123$");
//		map1.put("item", "ADIDAS ORIGINAL");
//		return new Object[][] {{map}, {map1}};
//	}
	
	// USING JSON DATA ARE CALLED
	// ***********************************************LEARN 172, 173, 174 ****************************************
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty
				("user.dir")+"\\src\\test\\java\\jsonFile\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
		

}
	

}
