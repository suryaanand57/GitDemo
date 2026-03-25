package sample.ExtentReports;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import base.TestComponents.BaseTest;

public class ExtentReportDemo extends BaseTest {
	
	ExtentReports extent;
	
	@BeforeTest
	public void reportConfig() {
		
		//********** ExtentSparkReporter - is used to create path for the report in project level
		String path = System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Surya Automation Results");
		reporter.config().setDocumentTitle("Surya QA");
		
		// ExtentReport - is the main class used for report generation
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Surya Anand Kumara");
		
	}
	
	@Test
	public void initialDemo() {
		// extent - should be called inside testcase and it needs to globally assigned
		extent.createTest("Initial Demo");
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		extent.flush();
		
	}

}
