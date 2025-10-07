package com.guru99.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListners implements ITestListener {
	
	ExtentSparkReporter htmlreporter;
	ExtentReports reports;
	ExtentTest test;
	
	public static ThreadLocal<ExtentTest> extentThreadLoacal=new ThreadLocal<ExtentTest>();
	
	public void ConfigureRepor() {
		htmlreporter=new ExtentSparkReporter("./Reports/SummaryReport.html");
		htmlreporter.config().setTheme(Theme.DARK);
		htmlreporter.config().setDocumentTitle("Summary Report");
		
		reports=new ExtentReports();
		reports.attachReporter(htmlreporter);
		reports.setSystemInfo("Browser", "Chrome");
		reports.setSystemInfo("Author", "Sateesh");
		reports.setSystemInfo("Feature", "Login");
		reports.setSystemInfo("OS", "Windows");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("On Test Start-Test Case Started");
		test= reports.createTest(result.getName());
		extentThreadLoacal.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("On Test Success-Test Case Success");
		test=extentThreadLoacal.get();
		test.log(Status.PASS, result.getName()+" : is Passed");
		test.pass(result.getName()+" : is Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("on Test Faliure-Test Case Failed");
		test.log(Status.FAIL, result.getName()+" : is Failed");
		String errormesg=result.getThrowable().getMessage();
		test.fail(errormesg);
		
		//Get the driver from BaseSetUp Method from Base Class and Capture the screenshot
		WebDriver driver=(WebDriver)result.getTestContext().getAttribute("driver");
		String base64Image=((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);
		
		test.addScreenCaptureFromBase64String(base64Image);
		
	}



	@Override
	public void onStart(ITestContext context) {
		System.out.println("On Start - Test Case Started");
		ConfigureRepor();
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("On Finish - Test Finished");
		reports.flush();
	}

	
	
}
