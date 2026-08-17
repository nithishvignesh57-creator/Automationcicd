package Vicky.Abscompo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.collect.Ordering;

import Vicky.pageobject.cardword;
import Vicky.pageobject.orderbtn;

public class Abselememt {

	public WebDriver driver;
	//  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     // wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
	
	public Abselememt(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	 @FindBy(css = "[routerlink*=cart]")
	    WebElement cartButton;
	 @FindBy(css = "[routerlink*=myorders]")
	    WebElement orderheader;
//  // Click cart button safely once animations conclude
//  wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']"))).click();
	public void elementToBeClickable(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void visbilityofele(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void visbilityofwebele(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	public void waittodisaaper(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}
	public cardword cardpageload() {
		
		cartButton.click();
		cardword cardy= new cardword(driver);
		return cardy;

	}
public orderbtn orderpageload() {
		
	orderheader.click();
	orderbtn otp= new orderbtn(driver);
		return otp;

	}
}
