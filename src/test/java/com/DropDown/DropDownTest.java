package com.DropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Utility.Helper;

public class DropDownTest {
	WebDriver driver = Helper.startBrowser("GC");
	@BeforeTest
	public void setUp() {
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
	}
	
	@Test
	public void data() throws Exception {
		WebElement countryDropdown = driver.findElement(By.id("country"));
		Select countryList = new Select(countryDropdown);
		
		countryList.selectByIndex(3);
		Thread.sleep(2000);
		countryList.selectByContainsVisibleText("India");
		Thread.sleep(2000);
		
		WebElement option = countryList.getFirstSelectedOption();
		String countryIndex = option.getText();
		System.out.println(countryIndex);
		
		List<WebElement> c_list = countryList.getOptions();
		int total_month = c_list.size();
		System.out.println("Total months count in list : " + total_month);
		
		for (WebElement ele : c_list) {
			String co_name = ele.getText();
			System.out.println("Country name in the list" + co_name);
		}
	}
	
	
	@AfterTest
	public void close() {
		driver.quit();
	}
}
