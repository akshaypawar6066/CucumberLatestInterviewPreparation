package runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/test/resources/features/OrangeHrm_LoginFeature.feature"},
		glue= {"stepDefinations", "hooks"},
		plugin = {
				"pretty",
				"json:target/cucumber-reports/cucumberReport.json",
				"html:target/cucumber-reports/cucumberReport.html",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
				},
		tags = "(@Smoke and @Sanity) or  not @wip"
		//dryRun = true
		)
public class OrangeHRMRunner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = true) 
	public Object[][] scenarios() {
		return super.scenarios();
	}
}
