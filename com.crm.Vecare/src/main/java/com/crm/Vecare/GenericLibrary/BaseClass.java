package com.crm.Vecare.GenericLibrary;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepositore.LoginPage;

	public class BaseClass {
		public static WebDriver driver;
		FileUtility f = new FileUtility();
		@BeforeSuite
		public void databaseConnection(){
			Reporter.log("Database connection succefully",true);
		}
		
		@BeforeTest
		public void launchBrowser() throws IOException {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
			String URL = f.readDataFromProperty("url");
			driver.get(URL);
			Reporter.log("Launched the browser successfully and navigate to VeCare",true);
		}
		@BeforeMethod
		public void loginToVeCare() throws IOException {
			String un = f.readDataFromProperty("username");
			String pwd = f.readDataFromProperty("password");
			LoginPage lp = new LoginPage(driver);
			lp.loginToVeCare(driver, un, pwd);
			
		}
		@AfterMethod
		public void logoutFromVeCare() {
			
		}
		@AfterTest
		public void closeBrowser() {
			driver.quit();
			
		}
		@AfterSuite
		public void disconnectFromdatabase() {
			Reporter.log("database disconnected successfully",true);
		}
		

}
