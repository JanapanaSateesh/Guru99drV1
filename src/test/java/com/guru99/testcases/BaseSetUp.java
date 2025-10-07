package com.guru99.testcases;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.guru99.utilities.ReadConfigData;
import com.guru99.utilities.ReadExcelData;

public class BaseSetUp {

	//public WebDriver driver;
	ReadExcelData exceldata;
	
	ThreadLocal<WebDriver> threadlocaldriver=new ThreadLocal<WebDriver>();
	
	@BeforeMethod(alwaysRun = true)
	public void SetUp(ITestContext context) throws InterruptedException, IOException {
		
		ReadConfigData configdata=new ReadConfigData();
		String browsername= configdata.getBrowserName();
		String url=configdata.getUrl();
		

		
		
		switch (browsername.toUpperCase()) {
			case "CHROME": 
				ChromeOptions options = new ChromeOptions();
				//options.addArguments("--headless");
				threadlocaldriver.set(new ChromeDriver());

			context.setAttribute("driver", threadlocaldriver.get());
							break;
			case "EDGE": threadlocaldriver.set(new EdgeDriver());
			context.setAttribute("driver", threadlocaldriver.get());
							break;

			default: throw new IllegalArgumentException("Please provide valid browser name");
			
		}
		
		threadlocaldriver.get().manage().window().maximize();
		threadlocaldriver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		threadlocaldriver.get().get(url);
		Thread.sleep(5000);
	}
	
	@AfterMethod(alwaysRun = true)
	public void TearDown() {
		threadlocaldriver.get().close();
	}
	
	
}
