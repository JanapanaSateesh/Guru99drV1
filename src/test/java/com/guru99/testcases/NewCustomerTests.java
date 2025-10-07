package com.guru99.testcases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.guru99.pages.AddNewAccount;
import com.guru99.pages.AddNewCustomerPage;
import com.guru99.pages.LoginPage;
import com.guru99.utilities.ExtentListners;
import com.guru99.utilities.ReadDataExcelProvider;


public class NewCustomerTests extends BaseSetUp {
	LoginPage loginpage;
	AddNewCustomerPage addnewcustomerpage;
	AddNewAccount addnewaccountpage;

	@Test(priority = 1,dataProviderClass = ReadDataExcelProvider.class,dataProvider = "TC003_ReadTestData_AddNewCustomer",groups = {"smoke","regression"})
	public void TC003_AddNewCustomer(String username, String password, String CustomerName,
			String DOB,
			String Address,
			String City,
			String State,
			String Pincode,
			String MobNo,
			String Email,
			String Pwd
			
			) throws InterruptedException {
		loginpage=new LoginPage(threadlocaldriver.get());
		addnewcustomerpage=new AddNewCustomerPage(threadlocaldriver.get());
		
		loginpage.LoginWithValidCred(username, password);
		addnewcustomerpage.CreateNewCustomer(CustomerName, DOB, Address, City, State, Pincode, MobNo, Email, Pwd);
	}
	
	@Test(priority = 2,dataProviderClass = ReadDataExcelProvider.class,dataProvider = "TC003_ReadTestData_AddNewCustomer",dependsOnMethods = "TC003_AddNewCustomer",groups = {"regression"})
	public void TC004_AddNewAccount(
			String username, String password, String CustomerName,
			String DOB,
			String Address,
			String City,
			String State,
			String Pincode,
			String MobNo,
			String Email,
			String Pwd) throws InterruptedException 
	{
		
		loginpage=new LoginPage(threadlocaldriver.get());
		addnewcustomerpage=new AddNewCustomerPage(threadlocaldriver.get());
		addnewaccountpage=new AddNewAccount(threadlocaldriver.get());
		
		loginpage.LoginWithValidCred(username, password);
		addnewcustomerpage.CreateNewCustomer(CustomerName, DOB, Address, City, State, Pincode, MobNo, Email, Pwd);
		addnewaccountpage.AddNewAccountSavings("2000");
	}
}
