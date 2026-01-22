package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginVIAPage {
	
	WebDriver driver;
	
	                      //Login page Locators
	By ManageGatewaySettings =By.xpath("//a[@href=\"/viaIndex/login\"]");
	By Advanced=By.xpath("//button[@id =\"details-button\"]");
	By proceed =By.id("proceed-link");
	By usernamefield= By.id("login_name");
	By passwordfield=By.id("login_password");
	By login=  By.id("btnLogin");
	
	                      // Dashboard page Quick links locators
	By WifiSettings =By.xpath("//a[@href='/networksettings/shownetworkSettings?settingFlag=wifi']");
	By FirmwareUpgrade =By.xpath("//a[@href='/firmware/updateFirmware']");
	//By EditActiveScreen =By.xpath("//a[@class='qlink-bg-blue open-se-template']");
	//By EditActiveScreen= By.className("qlink-bg-blue open-se-template");
	By EditActiveScreen= By.linkText("Edit Active Screen editor");
	By EditRoomName =By.linkText("Edit Room name");
	By ChangeHostName =By.xpath("(//a[@href='/networksettings/shownetworkSettings'])[2]");
	By NTPDateTime =By.linkText("NTP & Date/Time");
	By AddMiracastMirrroring =By.linkText("Add Miracast / Airplay");
	By AudioSettings =By.linkText("Audio Settings");
		
	
	
	
	                         // Constructor
    public LoginVIAPage(WebDriver driver) {
        this.driver = driver;
    }
	
	                         //Login page button Actions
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
	
	                       // Dashboard page Quick links methods
	public void clickWifiSettigs()
	{
		driver.findElement(WifiSettings).click();
	}
	
	public void clickFirmwareUpgrade()
	{
		driver.findElement(FirmwareUpgrade).click();
	}
	public void clickEditActiveScreen()
	{
		driver.findElement(EditActiveScreen).click();
	}
	public void clickEditRoomName()
	{
		driver.findElement(EditRoomName).click();
	}
	public void clickChangeHostName()
	{
		driver.findElement(ChangeHostName).click();
	}
	public void clickNTPDateTime()
	{
		driver.findElement(NTPDateTime).click();
	}
	public void clickAddMiracastMirrroring()
	{
		driver.findElement(AddMiracastMirrroring).click();
	}
	public void clickAudioSettings()
	{
		driver.findElement(AudioSettings).click();
	}
}
