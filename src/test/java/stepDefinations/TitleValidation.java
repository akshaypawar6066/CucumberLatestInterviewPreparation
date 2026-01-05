package stepDefinations;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.WaitUtil;

public class TitleValidation {
	
protected WebDriver driver;

	@Given("user launches the browser")
	public void launchTheBrowser() {
    
		DriverFactory.setDriver("Chrome");
		driver=DriverFactory.getDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
	}

	@When("user navigates to {string}")
	public void navigateToWebsitre(String urlToNavigate) {
        driver.get(urlToNavigate);
        WaitUtil.waitForPageLoad(driver);
	}

	@Then("page title should be {string}")
	public void validateTitleOfTheHomePage(String expectedTitle) {
		String actualTitle=driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle, "Title Mismatch! Expected:"+expectedTitle+" but found:"+actualTitle);
	}
	
	@Then("page URL should be {string}")
	public void validateUrlOfTheHomePage(String expectedUrl) {
		String acutalUrl=driver.getCurrentUrl();
		Assert.assertEquals(acutalUrl, expectedUrl, "URL Mismatch! Expected:"+expectedUrl+" but found:"+acutalUrl);
		driver.quit();
	}
	
	

}
