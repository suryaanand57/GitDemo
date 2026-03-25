package globalPropertiesOfTestcase.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {
	
	// static is used so that method can be called directly by class name ******** refer Listeners.java - global assigned
	public static ExtentReports getReportObject() {
	
	//********** ExtentSparkReporter - is used to create path for the report in project level
			String path = System.getProperty("user.dir")+"\\reports\\index.html";
			ExtentSparkReporter reporter = new ExtentSparkReporter(path);
			reporter.config().setReportName("Surya Automation Results");
			reporter.config().setDocumentTitle("Surya QA");
			
			// ExtentReport - is the main class used for report generation
			ExtentReports extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Tester", "Surya Anand Kumara");
			return extent;

}
}
