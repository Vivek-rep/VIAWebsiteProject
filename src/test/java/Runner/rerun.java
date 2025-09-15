package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "@target/FailedTestCases.txt",
				 glue = "StepDefinition", // ✅ corrected package name
				// tags ="@smoke and @regresssion",
				    plugin = {
				       "pretty",
				        "html:target/report.html",
				       // "rerun: target/FailedTestCases.txt"
				        }
		
		)
public class rerun {}
