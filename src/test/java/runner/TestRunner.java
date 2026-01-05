package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/test/resources/features/browserTitle.feature"},
		glue= {"stepDefinations"}
		)
public class TestRunner extends AbstractTestNGCucumberTests{
	

}



