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

public class AddNewAccount {

	 WebDriver driver;
	  Helpers helpers;
		
		public AddNewAccount(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//td[text()='Customer ID']//following-sibling::td")
		private WebElement CustomerIDEle;
		
		@FindBy(xpath = "//a[text()='New Account']")
		private WebElement NewActEle;
		
		@FindBy(name = "cusid")
		private WebElement CustomerIdInputEle;
		
		@FindBy(name = "inideposit")
		private WebElement InitialDepositInputEle;
		
		@FindBy(name = "button")
		private WebElement SubmitButtonEle;
		
		@FindBy(xpath = "//p[text()='Account Generated Successfully!!!']")
		private WebElement AccountCreationConfirmationEle;
		
		@FindBy(xpath = "//td[text()='Current Amount']//following-sibling::td")
		private WebElement CurrentAmtEle;
		
		public void AddNewAccountSavings(String Amount) {
			
			try {
				helpers=new Helpers(driver);
				ExtentTest test= ExtentListners.extentThreadLoacal.get();
				
				String CustomerId= helpers.GetText(CustomerIDEle);
				test.log(Status.PASS, "Extrcated Customer ID: "+CustomerId);
				System.out.println("Extracted Customer ID:"+CustomerId);
				NewActEle.click();
				test.log(Status.PASS, "Clicked on New Account Menu");
				CustomerIdInputEle.sendKeys(CustomerId);
				test.log(Status.PASS, "Enter Customer ID: "+CustomerId);
				InitialDepositInputEle.sendKeys(Amount);
				test.log(Status.PASS, "Enter Amount: "+Amount);
				helpers.ScrollDown();

				
				SubmitButtonEle.click();
				test.log(Status.PASS, "Click on Submit");
				helpers.ExplicitWait(AccountCreationConfirmationEle);
				helpers.AssertionsBoolean(AccountCreationConfirmationEle.isDisplayed(), true);
				String CurrentAmount=helpers.GetText(CurrentAmtEle);
				helpers.AssertionsStrings(CurrentAmount, Amount);
				System.out.println("Account Creation and Deposit Amount is Success");
			}catch (Exception e) {
				// TODO: handle exception
				throw e;
			}

			
		}
}
