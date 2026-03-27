package com.Octopussaas.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GeneratorDashboard {
	WebDriver driver;

	public GeneratorDashboard(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
public WebDriver getDriver() {
		return driver;
	}
	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	
	
@FindBy(xpath = "//h6[text()='Add News']")
private WebElement addnew;
@FindBy(xpath = "//li[@role='menuitem' and text()='Generator']")
private WebElement Generator;
@FindBy(xpath = "//input[contains(@id,'tag-option-checkbox')]")
private WebElement tagoptioncheckbox;
@FindBy(id="tag-add-button")
private WebElement tagaddbutton;
@FindBy(xpath ="//button[normalize-space()='Manage Future Services']")
private WebElement ManageFutureServices;
@FindBy(xpath = "//h6[normalize-space()='Next Service']/following::p[normalize-space()='N/A'][1]")
private WebElement NextService;

public WebElement getNextService() {
	return NextService;
}
public WebElement getManageFutureServices() {
	return ManageFutureServices;
}
public WebElement getTagaddbutton() {
	return tagaddbutton;
}
public WebElement getTagoptioncheckbox() {
	return tagoptioncheckbox;
}
public WebElement getAddnew() {
	return addnew;
}
public WebElement getGenerator() {
	return Generator;
}

}


