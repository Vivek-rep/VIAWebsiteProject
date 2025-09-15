package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	  private static WebDriver driver;

	    public static WebDriver initDriver(String browser) {
	        if (driver == null) {
	        	if(browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup(); // ✅ ensure correct driver version
	            driver = new ChromeDriver();
	            driver.manage().window().maximize();}
	        	else if(browser.equalsIgnoreCase("firefox")) {
	        		WebDriverManager.firefoxdriver().setup(); // ✅ ensure correct driver version
	        		driver = new FirefoxDriver();
		            driver.manage().window().maximize();}
	     
	        }
	        return driver;
	    }

	    public static WebDriver getDriver() {
	        return driver;
	    }

	    public static void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null;
	        }
	    }
	}
