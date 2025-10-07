package com.guru99.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.guru99.Helpers.Helpers;
import com.guru99.utilities.ExtentListners;

public class LoginPage {
  WebDriver driver;
  Helpers helpers;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "uid")            	// WebElement username= driver.findElement(By.name("uid"))
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(xpath = "//input[@name='btnLogin']")
	private WebElement loginButton;
	
	@FindBy(xpath = "//td[contains(text(),'Manger Id : ')]")
	private WebElement ManagerIdHomePageEle;
	
	
	public void enterUserName(String uname) {
		username.sendKeys(uname);
	}
	
	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void loginButtonClick() {
		loginButton.click();
	}
	
	
	//Test Methods
	public void LoginWithValidCredAndVerifyTitle(String username, String Pwd,String ExpectedTitle) throws InterruptedException {
		helpers=new Helpers(driver);
		
		enterUserName(username);
		enterPassword(Pwd);
		loginButtonClick();
		helpers.ExplicitWait(ManagerIdHomePageEle);
		String actualCurrentTitle=helpers.getTitle();
		System.out.println("Actual Title: "+actualCurrentTitle);
		Assert.assertEquals(actualCurrentTitle, ExpectedTitle);
			
	}
	
	public void LoginWithInValidCredAndVerifyErrorMsg(String wrongusername, String wrongpwd, String ErrorMsg) throws InterruptedException {
		helpers=new Helpers(driver);
		
		enterUserName(wrongusername);
		enterPassword(wrongpwd);
		loginButtonClick();
		helpers.ExplicitWaitAlert();
		Alert alert= helpers.Alerts();
		String alertmessage= alert.getText();
		System.out.println("Error Msg: "+alertmessage);
		alert.accept();
		Assert.assertEquals(alertmessage, ErrorMsg);
	}
	
	//General Login
	public void LoginWithValidCred(String username, String Pwd) throws InterruptedException {
		ExtentTest test= ExtentListners.extentThreadLoacal.get();
		helpers=new Helpers(driver);
		
		enterUserName(username);
		test.log(Status.PASS, "Entered Username : "+username);
		enterPassword(Pwd);
		test.log(Status.PASS, "Entered Password : "+Pwd);
		loginButtonClick();
		test.log(Status.PASS,"Clicked on Login Button");
			
	}

}
