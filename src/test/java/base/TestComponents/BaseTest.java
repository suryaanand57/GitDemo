package base.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import learnTestNG.pageobject.LandingPage;

public class BaseTest {
	
    public WebDriver driver;
    public LandingPage landingpage;
    
	public WebDriver intializeDriver() throws IOException {
		
		// properties class
		Properties prop = new Properties();
		// path is taken from GlobalData.properties file >> right click >> properties
		// System.getProperty("user.dir") -- this is used to get dynamic project path
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\globalPropertiesOfTestcase\\resources\\GlobalData.properties");
		prop.load(fis);
		// **** below line code is for using command prompt to change the browser when test executed using cmd
		// system.getproperty --- it means the variable browser going to mention in cmd is system level variable
		// EXPLANATION FOR BELOW LINE OF CODE
		// first - System.getProperty("browser") - this checks browser frokm cmd prompt
		// if browser value is given in cmd then it will be considered and System.getProperty("browser") this will be executed
		// if browser value is not given in cmd then prop.getProperty("browser") will be considered 
		// ********** below line is JAVA TERNARY OPERATOR *********** USED INSTEAD OF IF ELSE CONDITION
		//variable = (condition) ? expressionTrue : expressionFalse;
		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		// String browserName = is removed from below line and added to the above and below line is not needed anymore
		//prop.getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		}
		
		else if (browserName.equalsIgnoreCase("edge")) 
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	// *************** Code Taken from Data provider ********************************
		
		public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
			// READ JSON TO STRING
			@SuppressWarnings("deprecation")
			String jsonContent = FileUtils.readFileToString(new File(filePath));
			
			//String to Hashmap - Jackson Databind
			ObjectMapper mapper = new ObjectMapper();
			// Just remember these steps
			List<HashMap<String, String>> data = 
					mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {

			});
			return data;
		}
		
		// to take screenshot
		// webdriver driver is added because this is used in listener.java 
		//to take screenshot, for there driver needs to be available for that it is assigned here
		public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
			TakesScreenshot ts = (TakesScreenshot)driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
			FileUtils.copyFile(source, file);
			return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
		}
	
	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = intializeDriver();
		// LandingPage will be declared in global level so SubmitOrderTest.java can also have access
		landingpage = new LandingPage(driver);
	    landingpage.goToURL();
	    return landingpage;
	}
	
	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {
		driver.quit();
	}

}
