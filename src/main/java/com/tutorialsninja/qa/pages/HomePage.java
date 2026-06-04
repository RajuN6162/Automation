package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver Driver;

	//Objects
	@FindBy(xpath="//span[text()='My Account']")
	private WebElement myAccountDropMenu;
	
	@FindBy(linkText="Login")
	private WebElement LoginOption;
	
	@FindBy(linkText="Register")
	private WebElement registerOption;
	
	
	public HomePage(WebDriver driver) {
		
		this.Driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	public void clickOnMyAccountDropMenu() {
		
		myAccountDropMenu.click();
		
	}
	
	public void selectLoginOption() {
		
		LoginOption.click();
	}
	
	public void selectRegisterOption() {
		registerOption.click();
	}
	
	
}
