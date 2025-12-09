package teststore_basepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class TS_BaseClass {
	public static WebDriver driver;
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	protected String url = "https://automationteststore.com/";


	@BeforeTest
	public void browserLaunch() {
		reporter= new ExtentSparkReporter(".\\Reports\\teststore.html"); //set path
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("os", "Windows11");
		extent.setSystemInfo("Tester name", "Anjana");
		extent.setSystemInfo("Browsername", "Chrome");

		driver=new ChromeDriver();
		driver.get("https://automationteststore.com/");
		driver.manage().window().maximize();	

	}
	@AfterMethod
	public void browserclose(ITestResult result) throws IOException  {
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "test case failed is "+result.getName());
			test.log(Status.FAIL, "test case failed is "+result.getThrowable());

			String screenshotpath = screenshotMethod(driver, result.getName());
			test.addScreenCaptureFromPath(screenshotpath);		
		}
		else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, "test case skipped is " + result.getName());		
		}
		else if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "test case Passed is" + result.getName());

		}
	}
	public static String screenshotMethod(WebDriver driver, String screenshotname) throws IOException {
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		String destination = ".//Reports//screenshot//" + screenshotname + ".png";
		File dest = new File(destination);
		dest.getParentFile().mkdirs(); // creates directory if missing
		FileHandler.copy(src, dest);

		return dest.getAbsolutePath();
	}


	@AfterTest
	public void teardown() {
		extent.flush();
	}

}
