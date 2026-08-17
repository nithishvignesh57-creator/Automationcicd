package Vicky.Selinumsimpleproject;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v125.input.Input;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Vicky.pageobject.Landing;
import Vicky.pageobject.cardword;
import Vicky.pageobject.confirmationproduct;
import Vicky.pageobject.orderbtn;
import Vicky.pageobject.orderplace;
import Vicky.pageobject.productcat;
import Vicky.testcomponents.Basetest;
import Vicky.testcomponents.Retry5;

public class Test1 extends Basetest {
	String productName = "ADIDAS ORIGINAL";
  @Test(dataProvider="getData", groups = {"Purchase"}, retryAnalyzer=Retry5.class)
  public void submitorderss( HashMap<String,String> input) throws IOException
  {
    	
    	
        productcat prod7=    landingpage1.loginApplication(input.get("email"),input.get("password"));
        List<WebElement>  prodlist  =prod7.listItems();
    prod7.Addtocart2(input.get("productName"));
    cardword cardy=   prod7.cardpageload();
    Boolean cardsel=cardy.toselectcart(input.get("productName"));
    
    confirmationproduct checkoconfirmtPage =  cardy.checkorder();
    checkoconfirmtPage.selectioncountry("india");
    checkoconfirmtPage.waitForCountryResults();
    checkoconfirmtPage.waitForLoadingToDisappear();
    orderplace op=  checkoconfirmtPage.clickSubmitUsingJS();
    String confirmMessage= op.conmsg();
    Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    
    } 

@Test(dependsOnMethods= {"submitorderss"},retryAnalyzer=Retry5.class)
public void orderhistory() {
	productcat prod7=    landingpage1.loginApplication("Vicky@1234.com","Vicky@12345");
	orderbtn otp	=landingpage1.orderpageload();
	Assert.assertTrue(otp.VerifyOrderDisplay(productName));
}




//@DataProvider
//public Object[][] getData() throws IOException {
//	List<HashMap<String, String>> data = getjsondata(System.getProperty("user.dir")+"\\src\\test\\java\\Vicky\\data");
//	return new Object[][] { { data.get(0) }, { data.get(1) } };
//	
//}
@DataProvider
public Object[][] getData() throws IOException {
    // 1. Explicitly point to the exact .json file name at the end of the string
    String jsonPath = System.getProperty("user.dir") + "\\src\\test\\java\\Vicky\\data\\purchaseData.json";
    
    List<HashMap<String, String>> data = getjsondata(jsonPath);
    
    // 2. Dynamically allocate matrix space based on how many records are in the file
    Object[][] dataMatrix = new Object[data.size()][1];
    
    for (int i = 0; i < data.size(); i++) {
        dataMatrix[i][0] = data.get(i);
    }
    
    return dataMatrix;
}



	
}



        
        


