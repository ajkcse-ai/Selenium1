package com.test.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleTest {
	
	WebDriver driver;
	
	@Test
	public void Setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("Selenium Info");
		
		Thread.sleep(3000);
		
		driver.quit();
		
	}

	System.out.println("Testing from sub branch");

}
