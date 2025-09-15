package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginVIAPage {
	
	
	WebDriver driver;
	
	//Locators
	By ManageGatewaySettings =By.xpath("//a[@href=\"/viaIndex/login\"]");
	By Advanced=By.xpath("//button[@id =\"details-button\"]");
	By proceed =By.id("proceed-link");
	By usernamefield= By.id("login_name");
	By passwordfield=By.id("login_password");
	By login=  By.id("btnLogin");
	
	// Constructor
    public LoginVIAPage(WebDriver driver) {
        this.driver = driver;
    }
	
	//Actions
	public void clickManageGatewaySettings() 
	{
		
		//driver.findElement(Advanced).click();
		//driver.findElement(proceed).click();
		driver.findElement(ManageGatewaySettings).click();
		
	}
	
	public void enterusername(String username)
	{
		driver.findElement(usernamefield).sendKeys(username);
		
	}
	
	public void enterpasword(String password)
	{
		driver.findElement(passwordfield).sendKeys(password);
		
	}
	
	public void clicklogin()
	{
		driver.findElement(login).click();
		
	}
	

}
