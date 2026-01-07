package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    public static WebDriver driver;

    public void setDriver(WebDriver driver) {
        BasePage.driver = driver;
    }

    protected WebElement find(By locator) { //protected cause sa base page lng i reuse
        return driver.findElement(locator); //finding the element By then pass the locator(depends on what locator eg: name, id etc)
    }

    protected void set(By locator, String value) { //
        find(locator).sendKeys(value); //look we used the Webelement find method
    }

    protected void click(By locator) {
        find(locator).click();
    }
}
