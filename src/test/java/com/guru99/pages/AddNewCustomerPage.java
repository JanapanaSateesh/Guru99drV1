package com.guru99.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.guru99.Helpers.Helpers;
import com.guru99.utilities.ExtentListners;

import junit.framework.Assert;

public class AddNewCustomerPage {

	  WebDriver driver;
	  Helpers helpers;
		
		public AddNewCustomerPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//a[text()='New Customer']")
		private WebElement newcustomerEle;
		
		@FindBy(name = "name")
		private WebElement name;
		
		@FindBy(name = "dob")
		private WebElement dob;
		
		@FindBy(name = "addr")
		private WebElement address;
		
		@FindBy(name = "city")
		private WebElement city;
		
		@FindBy(name = "state")
		private WebElement stateEle;
		
		@FindBy(name = "pinno")
		private WebElement pinncodeEle;
		
		@FindBy(name = "telephoneno")
		private WebElement mobileEle;
		
		@FindBy(name = "emailid")
		private WebElement emailEle;
		
		@FindBy(name = "password")
		private WebElement passwordEle;
		
		@FindBy(name = "sub")
		private WebElement SubmitEle;
		
		@FindBy(xpath = "//p[text()='Customer Registered Successfully!!!']")
		private WebElement CustomerRegSuccessEle;
		
		public void CreateNewCustomer(String customername, String DtBOB,String Address,String City,String State, String Pincode, String MobNo, String EmailPrefix, String Password) throws InterruptedException {
			helpers=new Helpers(driver);
			ExtentTest test= ExtentListners.extentThreadLoacal.get();
			
			newcustomerEle.click();
			test.log(Status.PASS, "Clicked on New Customer Menu");
			name.sendKeys(customername);
			test.log(Status.PASS, "Entered Customer Name: "+customername);
			dob.sendKeys(DtBOB);
			test.log(Status.PASS, "Entered Customer DOB: "+DtBOB);
			address.sendKeys(Address);
			test.log(Status.PASS, "Entered Customer Address: "+Address);
			city.sendKeys(City);
			test.log(Status.PASS, "Entered Customer City: "+City);
			stateEle.sendKeys(State);
			test.log(Status.PASS, "Entered Customer State: "+State);
			pinncodeEle.sendKeys(Pincode);
			test.log(Status.PASS, "Entered Customer Pincode: "+Pincode);
			mobileEle.sendKeys(MobNo);
			test.log(Status.PASS, "Entered Customer Mobile No: "+MobNo);
			String CurrentDateAndTime=helpers.GenerateCurrentDateAndTime();
			emailEle.sendKeys(EmailPrefix+CurrentDateAndTime+"@gmail.com");
			helpers.ScrollDown();
			
			
			test.log(Status.PASS, "Entered Customer Email: "+EmailPrefix+CurrentDateAndTime);
			passwordEle.sendKeys(Password);
			test.log(Status.PASS, "Entered Customer Pwd: "+Password);
			SubmitEle.click();
			test.log(Status.PASS, "Click on Submit");
			boolean isVisible= CustomerRegSuccessEle.isDisplayed();
			System.out.println("Success Message Visibility: "+isVisible);
			
			Assert.assertEquals(true, isVisible);
			System.out.println("Successfully Created the New Customer");
			test.log(Status.PASS, "Verified Successfully Created");
		}
		
		
}
