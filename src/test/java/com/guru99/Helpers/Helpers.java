package com.guru99.Helpers;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Helpers {

	WebDriver driver;
	public Helpers(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getTitle() {
		String currentTitle= driver.getTitle();
		return currentTitle;
	}
	
	public void ScrollDown() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,400)");
	}
	
	public Alert Alerts() {
		Alert alert=driver.switchTo().alert();
		return alert;
	}
	
	public String GenerateCurrentDateAndTime() {
		 SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
	        String currentDateTime = sdf.format(new Date());
        return currentDateTime;
        
	}
	
	public void ExplicitWait(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void ExplicitWaitAlert() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());
	}
	
	public String GetText(WebElement ele) {
		String ActualText= ele.getText();
		return ActualText;
	}
	
	public void AssertionsStrings(String actual, String expected) {
		Assert.assertEquals(actual, expected);
	}
	
	public void AssertionsBoolean(boolean actual, boolean expected) {
		Assert.assertEquals(actual, expected);
	}
}
