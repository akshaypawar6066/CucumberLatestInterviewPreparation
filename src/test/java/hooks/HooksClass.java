package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import utils.ConfigReader;

public class HooksClass {
	@Before(order=0)
	public void setup() {
		// Try CLI
		String browser = System.getProperty("browser");

		// Fallback to config.properties
		if (browser == null || browser.isEmpty()) {
			browser = ConfigReader.getProperty("browser");
		}

		// Final fallback (default)
		if (browser == null || browser.isEmpty()) {
			browser = "chrome";
		}
		DriverFactory.setDriver(browser);
	}
	
	@Before(value= "@Sanity and @Smoke", order=1)
	public void hooksIntegrationWithTags() {
		System.out.println("This before hook runs only for scenarios tagged with BOTH @Sanity and @Smoke");
	}
	
	@After(order=2)
	public void captureScreenshotOnFailure(Scenario scenario) {
		WebDriver driver =DriverFactory.getDriver();
		if(scenario.isFailed() && driver!=null) {
			  byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
			  scenario.attach(screenshot, "image/png","Failure Screenshot");
		}
		
	}
	@After(order=1)
	public void tearDown() {
		DriverFactory.quitDriver();
	}
	
	
	
	/*
	
	@BeforeStep(order=1)
	public void beforeStep1() {
		System.out.println("Before Step1:");
	}
	
	@BeforeStep(order=2)
	public void beforeStep2() {
		System.out.println("Before Step2:");
	}
	
	
	@AfterStep(order=1)
	public void afterStep1() {
		System.out.println("After Step1:");
	}
	
	@AfterStep(order=2)
	public void afterStep2() {
		System.out.println("After Step2:");
	}
	*/
	

}
