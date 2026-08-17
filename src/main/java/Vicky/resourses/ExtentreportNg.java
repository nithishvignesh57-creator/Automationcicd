package Vicky.resourses;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentreportNg {
	public static ExtentReports config()
	{
		//ExtentReports, ExtentSparkReporter
	String path=	System.getProperty("user.dir")+"\\reports\\index.html";
	ExtentSparkReporter reporter= new ExtentSparkReporter(path);
	reporter.config().setReportName("Web Automation Testing");
	reporter.config().setDocumentTitle("Test Results");
	
	
	ExtentReports	extent= new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("Tester", "vignesh");
	return extent;
		
	}

}
