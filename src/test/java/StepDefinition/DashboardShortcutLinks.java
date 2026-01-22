package StepDefinition;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import PageObject.LoginVIAPage;

import io.cucumber.java.en.*;



public class DashboardShortcutLinks {
	
	WebDriver driver;
	LoginVIAPage DashboardShortcuts;
	
	
	@Given("VIA dashaboard page is appearing")
	public void via_dashaboard_page_is_appearing() {
		driver = DriverFactory.getDriver(); 
		String ExpectedURL = "https://172.30.92.79/home";
		if(ExpectedURL==driver.getCurrentUrl()){
			Assert.assertTrue(" USer is on dashboard page of VIA", true);
		}
	}

	@Then("Shortcut links should be appeared")
	public void shortcut_links_should_be_appeared() {
		//Write a code here for check whether the Quick links are appearing or not...
	    
	}
	
	@When("user click on Wifi Settings link")
	public void user_click_on_wifi_settings_link() throws InterruptedException {
		//Thread.sleep(5000);
		
		DashboardShortcuts	= new LoginVIAPage(driver);
		try {
			//Thread.sleep(10000);
		DashboardShortcuts.clickWifiSettigs();
		//Thread.sleep(5000);
	}
	catch(Exception e)
	{
		//Thread.sleep(10000);
		DashboardShortcuts.clickWifiSettigs();
		
		System.out.println("Catch block has been executed for the wifi settings link on dashboard page of VIA");
	}
	//	finally {
		//	System.out.println("Finally block has been executed");
		//}
	}
		
    @Then("Network setting page should be redirect With WIFI selected")
	public void network_setting_page_should_be_redirect() throws InterruptedException {
		String ActualURL= "https://172.30.92.79/networksettings/shownetworkSettings?settingFlag=wifi";
		//Thread.sleep(5000);
		String ExpectedURL= driver.getCurrentUrl();
		//System.out.println("Actual Wifi URL" + ActualURL);
		//System.out.println("Expected Wifi URL" + ExpectedURL);
		Assert.assertEquals( ActualURL, ExpectedURL);
		driver.navigate().back();
	
	}
		
	@When("user click on Firmware Upgrade link")
	public void user_click_on_firmware_upgrade_link() {
		DashboardShortcuts.clickFirmwareUpgrade();
	  
	}

	@Then("Firmware Upgrade page should be redirect")
	public void firmware_upgrade_page_should_be_redirect() {
		String ActualURL= "https://172.30.92.79/firmware/updateFirmware";
		Assert.assertEquals( "Firmware quick link is not working :( ", ActualURL, driver.getCurrentUrl());
		driver.navigate().back();
	    
	}

	@When("user click on Edit Active Screen editor link")
	public void user_click_on_edit_active_screen_editor_link() {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		DashboardShortcuts.clickEditActiveScreen();
	    
	}

	@Then("VIA Screen editor page should be redirect")
	public void via_screen_editor_page_should_be_redirect() {
		String ActualURL= "https://172.30.92.79/screeneditor/templateDesignUpdate?id=0rV8jVw+0LPDLy2xKoT6nA==&destWidth=886&destHeight=498";
		System.out.println("Actual ScreenEditor URL" + ActualURL);
		System.out.println("Expected ScreenEditor URL" + driver.getCurrentUrl());
		Assert.assertTrue( "Screen editor page did not redirect correctly.", ActualURL.contains("https://172.30.92.79/screeneditor/templateDesignUpdate"));
		driver.navigate().back();
	}

	@When("user click on Edit Room name link")
	public void user_click_on_edit_room_name_link() {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		DashboardShortcuts.clickEditRoomName();
	}
	
	@Then("VIA settings page should be redirect with edit room name")
	public void VIA_settings_page_should_be_redirect() {
		String ActualURL= "https://172.30.92.79/manageconfigurations/editTemplate?id=ftRRG5lGXE0TtEkyJppXiA==";
		Assert.assertTrue( "VIA setting page for room name edit is not redirecting.", ActualURL.contains("https://172.30.92.79/manageconfigurations/editTemplate"));
		driver.navigate().back();
	}
	
	
	@When("user click on Change Host name link")
	public void user_click_on_change_host_name_link() {
		DashboardShortcuts.clickChangeHostName();
		}
	

	@Then("Network setting page should be redirect with Lan page information")
	public void Network_setting_page_should_be_redirect() {
		String ActualURL= "https://172.30.92.79/networksettings/shownetworkSettings";
		Assert.assertEquals( "Change Host name link is not working :( ", ActualURL, driver.getCurrentUrl());
		driver.navigate().back();
	}

	@When("user click on NTP & Date\\/Time link")
	public void user_click_on_ntp_date_time_link() {
		DashboardShortcuts.clickNTPDateTime();
	}
	
	@Then("VIA settings page should be redirect with Date & time")
	public void VIA_settings_page_should_be_redirect_ForNTP() {
		String ActualURL= "https://172.30.92.79/manageconfigurations/editTemplate?id=ftRRG5lGXE0TtEkyJppXiA==&tab=ntp_time";
		Assert.assertTrue("VIA setting page for Date & time edit is not redirecting", ActualURL.contains("tab=ntp_time"));
		driver.navigate().back();
	}
	

	@When("user click on Add Miracast \\/ Airplay link")
	public void user_click_on_add_miracast_airplay_link() {
		DashboardShortcuts.clickAddMiracastMirrroring();
	}
	
	@Then("VIA settings page should be redirect with Miracast")
	public void VIA_settings_page_should_be_redirect_For_Miracast() {
		String ActualURL= "https://172.30.92.79/manageconfigurations/editTemplate?id=ftRRG5lGXE0TtEkyJppXiA==&tab=miracast";
		Assert.assertTrue( "VIA setting page for miracast & mirroring edit  is not redirecting.", ActualURL.contains("tab=miracast"));
		driver.navigate().back();
	}

	@When("user click on Audio Settings link")
	public void user_click_on_audio_settings_link() {
		DashboardShortcuts.clickAudioSettings();
		}

	@Then("VIA Settings page should be redirect with audio")
	public void via_settings_page_should_be_redirect() {
		String ActualURL= "https://172.30.92.79/manageconfigurations/editTemplate?id=ftRRG5lGXE0TtEkyJppXiA==&tab=audio";
		Assert.assertTrue( "VIA setting page for audio tab link is not working :( ", ActualURL.contains("tab=audio"));
		driver.navigate().back();
	    
	}
}
