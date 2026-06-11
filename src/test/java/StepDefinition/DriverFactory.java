package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	  private static WebDriver driver;

	    public static WebDriver initDriver(String browser) {
	        if (driver == null) {
	        	
	        	if(browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup(); // ✅ ensure correct driver version
	            driver = new ChromeDriver();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            driver.manage().window().maximize();
	            }
	        	else if(browser.equalsIgnoreCase("firefox")) {
	        		/*
	        	    WebDriverManager.firefoxdriver().setup(); // ✅ ensure correct driver version
	        		driver = new FirefoxDriver();
	        		*/
	        		
	        		FirefoxOptions options = new FirefoxOptions();
	        		options.addArguments("--headless");
	        		WebDriverManager.firefoxdriver().setup();
	        		driver = new FirefoxDriver(options);
		            driver.manage().window().maximize();}
	     
	        }
	        return driver;
	    }

	    public static WebDriver getDriver() {
	        return driver;
	    }

	    public static WebDriver quitDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null;
	        }
	        return driver;
	    
	    
	    }
	}
