package com.ExtentReports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import library.Reusability;

public class VerifyPageTitle {
	WebDriver driver;
	ExtentReports report;
	ExtentTest logger;
	@Test
	public void VerifyTitle() {
		report = new ExtentReports("C:/Testing_complete_material/Selenium/extent reports.html");
		logger = report.startTest("varify page title using assert");
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		logger.log(LogStatus.INFO, "Browser launch successfully");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		logger.log(LogStatus.INFO, "enter user in editbox");
		driver.findElement(By.id("password")).sendKeys("secret_sauce2");
		logger.log(LogStatus.INFO, "enter password in editbox");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		logger.log(LogStatus.INFO, "click on sign in button");
		Assert.assertTrue(driver.getTitle().contains("Swag Labs"), "user not able to login succesfully -invalid credentials");
		logger.log(LogStatus.INFO, "user succesfully login application");
	}
	@AfterMethod
	public void teardown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			String screenShotpath = Reusability.getCurrentDateTime();
			logger.log(LogStatus.FAIL, screenShotpath);
		}
		report.endTest(logger);
		report.flush();
		driver.get("C:/Testing_complete_material/Selenium/extent reports.html");
	}


}
