package stepDefinations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.ConfigReader;
import utils.WaitUtil;

public class OrangeHrmLoginSteps {
	protected WebDriver driver;
	
	@Given("user is on login page") 
	public void navigateToLoginPage() {
		driver =DriverFactory.getDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WaitUtil.waitForPageLoad(driver);
	}
	
	@When("user enters valid username and password")
	public void enterValidCredentails() {
		By username=By.xpath("//input[@placeholder='Username']");
		WaitUtil.waitForElementToBeVisible(driver, username);
		driver.findElement(username).sendKeys(ConfigReader.getProperty("validUsername"));
		
		By password=By.xpath("//input[@placeholder='Password']");
		WaitUtil.waitForElementToBeVisible(driver, password);
		driver.findElement(password).sendKeys(ConfigReader.getProperty("validPassword"));
	}
	
	@When("user enters invalid username and password")
	public void enterInValidCredentails() {
		By username=By.xpath("//input[@placeholder='Username']");
		WaitUtil.waitForElementToBeVisible(driver, username);
		driver.findElement(username).sendKeys(ConfigReader.getProperty("InValidUsername"));
		
		By password=By.xpath("//input[@placeholder='Password']");
		WaitUtil.waitForElementToBeVisible(driver, password);
		driver.findElement(password).sendKeys(ConfigReader.getProperty("InValidPassword"));
		
	}
	
	
	@And("user clicks on login button")
	public void clickOnLoginButton() {
		
		
		By loginButton=By.xpath("//button[normalize-space()='Login']");
		WaitUtil.waitForElementToBeVisible(driver, loginButton);
		driver.findElement(loginButton).click();
	}
	
	
	
	@Then("user should be logged in successfully")
	public void validateUserLoggedInSucceefully() {
		 WaitUtil.waitForPageLoad(driver);
		 
		String expectedUrl =ConfigReader.getProperty("dashboardUrl");
		String actualUrl =driver.getCurrentUrl();
		
		Assert.assertEquals(actualUrl, expectedUrl, "URL Mismatch: Expecting:"+expectedUrl+" But Found:"+actualUrl);
		
	}
	
	@Then("error message should be displayed")
	public void verifyUnSuccefulLogin() {
		By errorMessage=By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
		WaitUtil.waitForElementToBeVisible(driver, errorMessage);
		String expectedErrorMessage = "Invalid credentials";
		String actualErrorMessage= driver.findElement(errorMessage).getText().trim();
		
		Assert.assertEquals(expectedErrorMessage, actualErrorMessage, "Error Message mismatch! Expected:"+expectedErrorMessage+" But Found:"+actualErrorMessage);
		
	}
	
	@Then("validation message should be shown")
	public void verifyLoginWithEmptyCredentails() {
		
		By validationMessage=By.xpath("//div[@class='orangehrm-login-slot-wrapper']//div[1]//div[1]//span[1]");
		WaitUtil.waitForElementToBeVisible(driver, validationMessage);
		
		String expectedErrorMessage = "Required";
		String actualErrorMessage= driver.findElement(validationMessage).getText().trim();
		
		Assert.assertEquals(expectedErrorMessage, actualErrorMessage, "Validation Message mismatch! Expected:"+expectedErrorMessage+" But Found:"+actualErrorMessage);
		
		
	}

}
