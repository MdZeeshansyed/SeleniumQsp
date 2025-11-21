package com.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageAmazon {
	
	@FindBy(id = "nav-cart")
	private WebElement addToCart;
	
	@FindBy(xpath = "//div[text()='EN']")
	private WebElement language;
	
	@FindBy(id = "nav-logo-sprites")
    private WebElement amazonLogo;
	
    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(id = "nav-link-accountList")
    private WebElement accountAndLists;
    
    HomePageAmazon(WebDriver driver){
    	PageFactory.initElements(driver, this);
    }
}