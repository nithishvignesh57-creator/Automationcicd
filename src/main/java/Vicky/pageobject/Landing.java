package Vicky.pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Vicky.Abscompo.Abselememt;

public class Landing extends Abselememt {
WebDriver driver;

public Landing(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy (id="userEmail")
WebElement useremail;

@FindBy (id="userPassword")
WebElement pwd;

@FindBy (xpath="//input[@id='login']")
WebElement loginbtn;
//.ng-tns-c4-3.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
@FindBy(css = ".flyInOut")
WebElement errorMessage;


public productcat loginApplication(String email, String password) {
	useremail.sendKeys(email);
	pwd.sendKeys(password);
	loginbtn.click();
	 productcat prod7= new productcat(driver);
	 return prod7;
}
public void goTo() {
	 driver.get("https://rahulshettyacademy.com/client/#/auth/login");
}
public String getEroormsg() {
    // Call your custom abstract parent wait utility class method
    visbilityofwebele(errorMessage); 
    
    return errorMessage.getText();
}

	}


