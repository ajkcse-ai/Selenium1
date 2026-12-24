package com.test.demo.pages;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;


	public class LoginPageTest {

	    WebDriver driver;

	    // Old way (without @FindBy):
	    // WebElement username = driver.findElement(By.id("user-name"));

	    @FindBy(id = "user-name")
	    WebElement username;

	    @FindBy(id = "password")
	    WebElement password;

	    @FindBy(id = "login-button")
	    WebElement btnLogin;
	    
	    public void login(String user, String pass) {
	        username.sendKeys(user);
	        password.sendKeys(pass);
	        btnLogin.click();
	    }
	    
	    public void test() {
	    	System.out.println("Test method executed");
	    }
	    

}
