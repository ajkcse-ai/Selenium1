package com.test.demo;

import org.testng.annotations.Test;

public class DemoE2E {	

	@Test(groups = "Smoke")
	public void sampleTest() {
		System.out.println("Chekcing a new maven project");
	}
	
	@Test(groups = {"Smoke","Regression"})
	public void sampleTest1() {
		System.out.println("This is my 2nd Test case");
	}
	
	
}
