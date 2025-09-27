package E_Commerce_Application_resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	public static ExtentReports getReportObject() {
		String path = System.getProperty("user.dir") +"/reports/index.html";
		/*String timestamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
		 path = System.getProperty("user.dir") + "/reports/Report_" + timestamp + ".html";*/
		ExtentSparkReporter reporter = new  ExtentSparkReporter(path);
		reporter.config().setReportName("Automation Report");
		reporter.config().setDocumentTitle("Test Results");
		
		ExtentReports report = new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("Tester", "Ashmi");
		report.setSystemInfo("BrowserUsed", "Chrome");
		return report;
	}
	

}
