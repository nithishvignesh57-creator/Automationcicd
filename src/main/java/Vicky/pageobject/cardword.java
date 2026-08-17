package Vicky.pageobject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Vicky.Abscompo.Abselememt;

public class cardword extends Abselememt {
WebDriver driver;

public cardword(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy (css=".cartSection h3")
List<WebElement> cartcollection;

@FindBy (css=".totalRow button")
WebElement check;

By tooast= By.cssSelector(".ng-animating");

       // Cart Verification
//List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
//Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
//Assert.assertTrue(match);
//
//// Checkout flow
////driver.findElement(By.cssSelector(".totalRow button")).click();
//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

public List<WebElement> cartselection() {
	return cartcollection;
}

public Boolean toselectcart(String productName) {
	
	Boolean match =  cartselection().stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
	//Assert.assertTrue(match);
	return match;
}
//// Now the element is clear and safely clickable
//driver.findElement(By.cssSelector(".totalRow button")).click();
public confirmationproduct checkorder() {
	check.click();
	waittodisaaper(tooast);
	 confirmationproduct checkoconfirmtPage = new confirmationproduct(driver);
	 return checkoconfirmtPage;
}











	}


