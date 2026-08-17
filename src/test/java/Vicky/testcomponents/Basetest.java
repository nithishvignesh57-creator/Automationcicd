package Vicky.testcomponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import Vicky.pageobject.Landing;

public class Basetest {
	// 1. ThreadLocal container to isolate drivers per thread
	public static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();
	public Landing landingpage1;
	 protected WebDriver driver;
	public WebDriver initializedriver() throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\Selinumsimpleproject\\src\\main\\java\\Vicky\\resourses\\globaldata.properties");
		prop.load(fis);
		  //String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");//maven
		String browserName = prop.getProperty("browser");
		WebDriver driver = null;
		
		if (browserName.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", "E:\\chromedriver.exe");
			
			// 2. Disable broken CDP protocols for modern Chrome versions
			ChromeOptions options = new ChromeOptions();
			options.setCapability("se:bidiEnabled", false);
			options.setCapability("se:cdpEnabled", false);
			options.addArguments("--remote-allow-origins=*");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--no-sandbox");
			
			driver = new ChromeDriver(options);
		} else if (browserName.equalsIgnoreCase("firefox")) {
			// firefox implementation
		} else if (browserName.equalsIgnoreCase("edgebrowser")) {
			// edgebrowser implementation
		}
		
		// 3. Store the driver locally inside the active executing thread
		threadDriver.set(driver);
		
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		getDriver().manage().window().maximize();
		return getDriver();
	}

	// 4. Helper method to easily fetch the correct thread's driver instance
	public static WebDriver getDriver() {
		return threadDriver.get();
	}

	public List<HashMap<String, String>> getjsondata(String path) throws IOException {
		String jsonContent = FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);
		ObjectMapper mapper = new ObjectMapper();
		return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});
	}

	public static String getScreenshot(String testcasename, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testcasename + ".png");
		FileUtils.copyFile(src, file);
		return System.getProperty("user.dir") + "//reports//" + testcasename + ".png";
	}

	// 5. CRITICAL: Changed from @BeforeTest to @BeforeMethod for safe parallel setups
	@BeforeMethod(alwaysRun=true)
	public Landing launchApplication() throws IOException {
		WebDriver driver = initializedriver();
		landingpage1 = new Landing(driver);
		landingpage1.goTo();
		return landingpage1;
	}

	// 6. CRITICAL: Changed from @AfterTest to @AfterMethod
	@AfterMethod(alwaysRun=true)
	public void Teardown() {
		if (getDriver() != null) {
			getDriver().quit(); // Use quit() instead of close() to clean memory links
			threadDriver.remove(); // Erases references from current thread stack
		}
	}
}
