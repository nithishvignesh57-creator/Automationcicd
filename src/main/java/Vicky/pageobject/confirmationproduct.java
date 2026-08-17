package Vicky.pageobject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Vicky.Abscompo.Abselememt;

public class confirmationproduct extends Abselememt {
WebDriver driver;

public confirmationproduct(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy (css="[placeholder='Select Country']")
WebElement selectcountry;

@FindBy (xpath = "(//button[contains(@class, 'ta-item')])[2]")
WebElement optionselect;
@FindBy(css = ".action__submit")
private WebElement submitButton;

By result= By.cssSelector(".ta-results");
By load4=By.cssSelector(".ng-animating");

//Actions a = new Actions(driver);
//a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
//
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
//// Submit order
////  driver.findElement(By.cssSelector(".action__submit")).click();
//
//// Wait for any animations to fully disappear from view
//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
//
//// Safely click the submit button
//WebElement  submitBtn = driver.findElement(By.cssSelector(".action__submit"));
//JavascriptExecutor js = (JavascriptExecutor) driver;
//js.executeScript("arguments[0].click();", submitBtn);
public void selectioncountry(String countryname) {
	Actions a = new Actions(driver);
	a.sendKeys(selectcountry, countryname).build().perform();
	
}
public void waitForCountryResults() {
	visbilityofele(result);
	optionselect.click();

}
public void waitForLoadingToDisappear() {
	waittodisaaper(load4);
	
}
public orderplace clickSubmitUsingJS() {
	//WebElement  submitBtn = driver.findElement(By.cssSelector(".action__submit"));
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	 wait.until(ExpectedConditions.visibilityOf(submit));
//     JavascriptExecutor js = (JavascriptExecutor) driver;
//     js.executeScript("arguments[0].click();", submit);
	 wait.until(ExpectedConditions.visibilityOf(submitButton));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    // Fix: Changed arguments.click() to arguments[0].click()
	    js.executeScript("arguments[0].click();", submitButton);
	    orderplace op= new orderplace(driver);
	    return op;
}
	}


