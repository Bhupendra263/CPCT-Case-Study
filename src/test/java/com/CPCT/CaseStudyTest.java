package com.CPCT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utility.Helper;
import library.Reusability;

public class CaseStudyTest {
	public WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=Helper.startBrowser("Chrome" , "https://www.google.com/maps");
		
//		a. Go to the below URL: https://www.google.com/maps/
		driver.get("https://www.google.com/maps");
		
	}
	@Test
	public void CaseStudy() throws Exception {		
		
//		b. Search for "Wankhede Stadium" and then click on Maps"
		driver.findElement(By.name("q")).sendKeys("Wankhede Stadium"+Keys.ENTER);
		
//		c. Save the screen shot image at this test execution instant
		Reusability.capturedscreenshots(driver, "Search Result of Wankhede Stadium");
		
//		d. Verify the Text Present "Stadium" in the left frame
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("DkEaL")));
		String text = el.getText();
		if(text.equals("Stadium")) {
			System.out.println("Test Verification SUCESS");
		}else {
			System.out.println("Test Verification Failed");
		}
		
//e. Verify the Title "Wankhede Stadium - Google Maps"
		String Title =driver.getTitle();
		if(Title.equals("Wankhede Stadium - Google Maps")) {
			System.out.println("Title Verification SUCESS");
		}else {
			System.out.println("Title Verification Failed");
		}
		
//		f. Print the ratings point and number of reviews in the console.
		String rating = driver.findElement(By.xpath("//span[contains(text(),'4.5')]")).getText();
		String Norating = driver.findElement(By.xpath("//div[normalize-space()='39,951 reviews']")).getText();
		System.out.println("Ratings point : "+rating);
		System.out.println("Number of reviews : "+Norating);

//		g. Verify that link is Present "mumbaicricket.com" on the left frame.
		
		WebElement Website = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'mumbaicricket.com')]")));
		String websitecheck = Website.getText();
		if(websitecheck.equals("mumbaicricket.com")) {
			System.out.println("Website Link Verification SUCESS");
		}else {
			System.out.println("Website Link Verification Failed");
		}
		
//		h. Print the address appearing above the "mumbaicricket.com"		
		String address = driver.findElement(By.xpath("//div[contains(@class,'Io6YTe fontBodyMedium kR99db fdkmkc')][normalize-space()='Netaji Subhash Chandra Bose Rd, Churchgate, Mumbai, Maharashtra 400020']")).getText();
		System.out.println("Address is : "+address);

//		i. Verify that the phone number "022 2279 5500" is present
		
		WebElement Phoneno = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("DkEaL")));
		String phoneNo = Phoneno.getText();
		if(phoneNo.equals("022 2279 5500")) {
			System.out.println("Sucess: Phone number Found");
		}else {
			System.out.println("Failed: Phone number Not Found");
		}
		
//		J. Save the screen shot image at this test execution instant
		Reusability.capturedscreenshots(driver, "Test execution instant");
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	
}
}