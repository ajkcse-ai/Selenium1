package com.test.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleTest2 {
	
	WebDriver driver;
	
	@Test
	public void Setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("Java Info");
		
		Thread.sleep(3000);
		
		System.out.println("Google 2 Test");
		
		driver.quit();
		
	}

}
