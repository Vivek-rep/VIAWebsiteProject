package StepDefinition;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObject.LoginVIAPage;
import io.cucumber.java.en.*;
import io.cucumber.messages.types.Duration;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class VIAStepDefinition {
	
	WebDriver driver;
	
	LoginVIAPage lpom;   //creating object of POM class to access.
	
	@Given("VIA login page is appearing")
	public void via_login_page_is_appearing() {
		
		 driver = DriverFactory.getDriver();        // ✅ always from DriverFactory
		 String loginURL =
			        ConfigReader.getProperty("base.url") + "/viaIndex/index";
		driver.get(loginURL);
		
	}

	@And("user click on manage configuration setting for login")
	public void user_click_on_manage_configuration_setting_for_login() {
		
		lpom = new LoginVIAPage(driver);    // ✅ init page object only now
		lpom.clickManageGatewaySettings();
	    
	}

	@When("user enter {string} and {string}")
	public void user_enter_and(String username, String password) {
		lpom.enterusername(username);
		lpom.enterpasword(password);
	    
	}

	@And("click on login button")
	public void click_on_login_button() {
		lpom.clicklogin();
		
	    
	}

	@Then("VIA Dashboard page should be appeared")
	public void via_dashboard_page_should_be_appeared() throws InterruptedException {
	   String ExpectedURL=ConfigReader.getProperty("base.url") + "/home";
	 Thread.sleep(2000);
	   String ActualURL=driver.getCurrentUrl();
	   
	   Assert.assertEquals("❌ Login did not redirect to Dashboard!",ExpectedURL, ActualURL);	   
	}
}
