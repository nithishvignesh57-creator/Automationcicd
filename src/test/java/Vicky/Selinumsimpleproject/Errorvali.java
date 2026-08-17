package Vicky.Selinumsimpleproject;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v125.input.Input;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import Vicky.pageobject.Landing;
import Vicky.pageobject.cardword;
import Vicky.pageobject.confirmationproduct;
import Vicky.pageobject.orderplace;
import Vicky.pageobject.productcat;
import Vicky.testcomponents.Basetest;
import Vicky.testcomponents.Retry5;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver; // Added missing import
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Vicky.pageobject.cardword;
import Vicky.pageobject.productcat;
import Vicky.testcomponents.Basetest;

public class Errorvali extends Basetest {

    @Test(groups = {"ErrorHandling"},retryAnalyzer=Retry5.class)
    public void loginerrorvalidation() throws IOException {
        // 1. Assign the current thread's active driver instance to the class field
        this.driver = Basetest.getDriver();
        
        String productName = "ADIDAS ORIGINAL";
        landingpage1.loginApplication("hgh@1234.com", "Vicky45");
        Assert.assertEquals("Incorrect email or password.", landingpage1.getEroormsg());   
        
        // REMOVED driver.close(); -> Basetest @AfterMethod handles this cleanly!
    }

    @Test(retryAnalyzer=Retry5.class)
    public void productvalidation() throws IOException {
        // 2. Assign the current thread's active driver instance to the class field
        this.driver = Basetest.getDriver();
        
        String productName = "ADIDAS ORIGINAL";
        productcat prod7 = landingpage1.loginApplication("Nith@1234.com", "Vicky@12345");
        List<WebElement> prodlist = prod7.listItems();
        prod7.Addtocart2(productName);
        cardword cardy = prod7.cardpageload();
        Boolean match = cardy.toselectcart(productName);
        Assert.assertTrue(match);
    }
    
    // REMOVED the meardown() @Test block completely. 
    // Basetest's Teardown hook automatically closes your sessions now.
}


        
        


