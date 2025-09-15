package StepDefinition;

	import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;

	public class Hooks {
		

	    private WebDriver driver;

	    @Before
	    public void setUp() {
	        driver = DriverFactory.initDriver("firefox"); // ✅ initialize driver
	    }

	    @After
	    public void tearDown(Scenario scenario) {
	        driver = DriverFactory.getDriver(); // ✅ fetch driver
	        if (driver != null) {
	            if (scenario.isFailed()) {
	                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	                scenario.attach(screenshot, "image/png", "Failed Step Screenshot");
	            }
	            DriverFactory.quitDriver(); // ✅ quit safely
	        }
	    }
	}


