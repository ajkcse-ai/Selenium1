package com.test.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleTest3 {
	
	WebDriver driver;
	
	@Test(groups = {"Priority1"})
	public void Setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("AI Info");
		
		System.out.println("Google 3 Test");
		
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
