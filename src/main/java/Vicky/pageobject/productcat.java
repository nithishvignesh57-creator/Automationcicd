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

import Vicky.Abscompo.Abselememt;

public class productcat extends Abselememt {
WebDriver driver;

public productcat(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy (css=".mb-3")
List<WebElement> listproducts;

By select=By.cssSelector(".mb-3");
By f2= By.cssSelector("b");
By body=By.cssSelector(".card-body button:last-of-type");
By load= By.cssSelector("#toast-container");
By blink= By.cssSelector(".ng-animating");



public List<WebElement> listItems() {
	visbilityofele(select);
	return listproducts;	
	
}

public WebElement specficitem(String productName) {
	WebElement prod =  listItems().stream()
			.filter(product -> product.findElement(f2).getText().equals(productName))
			.findFirst()
			.orElseThrow(() -> new RuntimeException("Product not found: " + productName));
			return prod;
	
}


public void Addtocart2(String productName) {
	WebElement prod=	specficitem(productName);
	prod.findElement(body).click();
	visbilityofele(load);
	waittodisaaper(blink);
	
}


	}


