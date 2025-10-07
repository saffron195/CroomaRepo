package Pages;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Base.BaseTest;

public class Listener implements ITestListener {
	 
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;
 
    @Override
    public void onStart(ITestContext context) { 
        String repName;
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); // timestamp
        repName = "Test-Report-" + timeStamp + ".html";
 
        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); // report location
        sparkReporter.config().setDocumentTitle("Crooma Automation Project"); // title of report
        sparkReporter.config().setReportName("Crooma Reports"); // report name
        sparkReporter.config().setTheme(Theme.DARK);
 
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "Crooma live website");
        extent.setSystemInfo("Operating System", System.getProperty("os.name"));
        extent.setSystemInfo("User Name", System.getProperty("user.name"));  
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Tester", "user");
    }
 
    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
        test.info("Test Started: " + result.getName());
    }
 
    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed: " + result.getName());
    }
 
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
 
     // Get the driver from the test instance
   Object testClass = result.getInstance();
   WebDriver driver = ((BaseTest) testClass).driver;
  
        try {
           
        	TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            String path = "C:\\Users\\Admin\\Desktop\\crooma\\Screenshot\\output.png";
            File destFile = new File(path);
            FileHandler.copy(srcFile, destFile);
           System.out.println("Screenshot saved at: " + path);
        
        }
        catch (IOException e) {
            e.printStackTrace();
       
       }
          }
     
    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test Skipped: " + result.getName());
        test.skip(result.getThrowable());
    }
   
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not used in most cases
    }
 
    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("Extent Report Flushed.");
    }
}