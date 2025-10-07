package com.guru99.testcases;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.guru99.pages.LoginPage;
import com.guru99.utilities.ExtentListners;
import com.guru99.utilities.ReadDataExcelProvider;


public class LoginTests extends BaseSetUp {

 LoginPage loginpage;
	
	@Test(priority = 1,dataProviderClass = ReadDataExcelProvider.class,dataProvider = "TC001_ReadTestData", groups = {"smoke","sanity","regression","loginfeature"})
	public void TC001_LoginWithValidCredAndVerifyTitle(String username, String password,String ExpectedTitle) throws InterruptedException {
		loginpage=new LoginPage(threadlocaldriver.get());
		loginpage.LoginWithValidCredAndVerifyTitle(username,password,ExpectedTitle);
	}
	
	
	@Test(priority = 2,dataProviderClass = ReadDataExcelProvider.class,dataProvider = "TC002_ReadTestData",groups = {"sanity","regression","loginfeature"})
	public void TC002_LoginWithInValidCredAndVerifyErrorMsg(String username, String password, String ErrorMsg) throws InterruptedException {
		loginpage=new LoginPage(threadlocaldriver.get());
		loginpage.LoginWithInValidCredAndVerifyErrorMsg(username,password,ErrorMsg);
	}


}
