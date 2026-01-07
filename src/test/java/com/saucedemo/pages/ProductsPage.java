package com.saucedemo.pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePage{

    private By productsHeader = By.xpath("//span[text()='Products']"); //declare value as this so we know we are in producst page

    public Boolean isProductsHeaderDisplayed() { //method to check if we are in products page since there is prducst span text on it
        return find(productsHeader).isDisplayed();
    }
}
