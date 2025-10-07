package com.guru99.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class ReadDataExcelProvider {

	@DataProvider
	public String[][] TC001_ReadTestData() throws IOException {
		String[][] data= ReadExcelData.getData("TC001Data");
		
		return data;
	}
	
	@DataProvider
	public String[][] TC002_ReadTestData() throws IOException {
		String[][] data= ReadExcelData.getData("TC002Data");
		return data;
	}
	
	@DataProvider
	public String[][] TC003_ReadTestData_AddNewCustomer() throws IOException {
		String[][] data= ReadExcelData.getData("TC003Data");
		return data;
	}
}
