package Vicky.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Vicky.Abscompo.Abselememt;

public class orderplace extends Abselememt {
WebDriver driver;

public orderplace(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy (css=".hero-primary")
WebElement ordermsg;



public String conmsg() {
	String confirmMessage=ordermsg.getText();
	return confirmMessage;
	
}


// Confirmation validation
//String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
//Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
//
//driver.quit(); // Use quit to close all open browser windows and free up memory hooks

	}


