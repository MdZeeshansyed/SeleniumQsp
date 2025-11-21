package com.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageAmazon {

    @FindBy(xpath = "//i[@class='a-icon a-icon-logo']")
    private WebElement amazonLogo;

    @FindBy(id = "ap_email")
    private WebElement emailOrMobileField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "ap_password")
    private WebElement passwordField;

    @FindBy(id = "signInSubmit")
    private WebElement signInButton;
    
    LoginPageAmazon(WebDriver driver){
    	PageFactory.initElements(driver, this);
    }
}