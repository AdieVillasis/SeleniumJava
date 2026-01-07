package com.saucedemo.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage { //make sure to extend to basepage so that we can inherit the basepage methods
    //declaring variables
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.xpath("#login_button_container h3");

    public void setUsername(String username) {
        set(usernameField, username); //this is the method from basepage just need to pass the correct values
    }                                   // locator, value/string text

    public void setPassword(String password) {
        set(passwordField, password);
    }

    public ProductsPage clickLoginButton() { //make sure to include the products page classname
        click(loginButton);  //after clicking this it will transition to another page if success
        return new ProductsPage(); //return the products page in which it will transition to another page so that u can run the testscripts for the products page
    }

    public ProductsPage login(String username, String password) {
        setUsername(username);
        setPassword(password);
        return clickLoginButton();
    }

    public String getErrorMessage() {
        return find(errorMessage).getText();
    }

}
