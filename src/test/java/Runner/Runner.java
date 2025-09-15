package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.*;


@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/Login.feature",
    glue = "StepDefinition", // ✅ corrected package name
    plugin = {
       "pretty",
        "html:target/report.html",
        //"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        "rerun:target/FailedTestCases.txt"
        
    }
   // monochrome = true
)
public class Runner { }