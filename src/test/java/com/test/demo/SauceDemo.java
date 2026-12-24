package com.test.demo;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test demonstrating usage of the Page Object Model (POM).
 * This test extends BaseTest which provides WebDriver setup/teardown,
 * and it uses LoginPage to interact with the login screen.
 */
public class SauceDemo extends BaseTest {

    @Test
    public void loginWithValidUser_shouldSeeInventory() {
        // Arrange - page object
        LoginPage login = new LoginPage(driver);
        login.open();

        // Act - perform login using the page object's method
        login.loginAs("standard_user", "secret_sauce");

        // Assert - login succeeded if the inventory container is visible
        Assert.assertTrue(driver.findElement(By.id("inventory_container")).isDisplayed(),
                "Expected inventory container to be visible after login");
    }

    @Test
    public void loginWithInvalidUser_shouldShowError() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.loginAs("wrong_user", "wrong_password");

        Assert.assertTrue(login.getErrorMessage().contains("do not match"),
                "Expected an error message for invalid credentials");
    }
}