package com.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage {

	@FindBy(id = "nav-cart")
    private WebElement cartIcon;

    @FindBy(xpath = "//h1[contains(text(),'Shopping Cart')]")
    private WebElement cartTitle;

    @FindBy(xpath = "(//span[@class='a-truncate-cut'])[1]")
    private WebElement firstCartItemName;

    @FindBy(id= "productTitle")
    private WebElement productTitle;

    @FindBy(name = "proceedToRetailCheckout")
    private WebElement proceedToCheckoutButton;
    
    AddToCartPage(WebDriver driver){
    	PageFactory.initElements(driver, this);
    }
}