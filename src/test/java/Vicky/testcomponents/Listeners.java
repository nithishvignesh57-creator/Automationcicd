package Vicky.testcomponents;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import Vicky.resourses.ExtentreportNg;

public class Listeners extends Basetest implements ITestListener {
    ExtentReports extent = ExtentreportNg.config();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); 

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test); 
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // 1. Fallback initialization if a setup block crashed before onTestStart could run
    	// 1. Fallback initialization if setup blocks crashed before onTestStart
        if (extentTest.get() == null) {
            ExtentTest fallbackTest = extent.createTest(result.getMethod().getMethodName() + " - Setup Failure");
            extentTest.set(fallbackTest);
        }

        // Log the actual test failure exception details
        extentTest.get().fail(result.getThrowable());
        
        // 2. CLEAN FIX: Pull the driver safely using your ThreadLocal getter method
        WebDriver driver = Basetest.getDriver();
        
        if (driver != null) {
            try {
                // Capture and attach the screenshot
                String filepath = getScreenshot(result.getMethod().getMethodName(), driver);
                extentTest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
            } catch (Exception e) {
                extentTest.get().warning("Could not attach screenshot: Driver instance was unavailable.");
            }
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
