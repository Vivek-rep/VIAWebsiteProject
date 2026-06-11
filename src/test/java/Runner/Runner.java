package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.*;


@RunWith(Cucumber.class)
@CucumberOptions(
    features =  {"src/test/resources/features//01_Login.feature",
    		  "src/test/resources/features//02_DashboardShortcuts.feature"},
    glue = "StepDefinition", // ✅ corrected package name
   // dryRun=true, //To match all the feature file steps are implemented in stepDefinition class.
    		  // tags ="@RegressionTest",
    plugin = {
       "pretty",
       "html:target/cucumber-reports",
       "json:target/cucumber.json",
     
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        "rerun:target/FailedTestCases.txt"
        
    }
    //monochrome = true
    
)
public class Runner { }


