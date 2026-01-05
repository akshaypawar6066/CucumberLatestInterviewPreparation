package stepDefinations;

import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AccountCreationSteps {
	
	@Given("User should be at account page")
	public void naviateToAccountPage() {
		System.out.println("User navigated to Create Account page:");
	}
	
	@When("User enters account holder and nominee details")
	public void enterAccountHolderAndNomineeDetails(DataTable dataTable) {
		List<Map<String, String>> data=dataTable.asMaps(String.class, String.class);
		
		  for(Map<String, String> row:data) {
			  String firstName = row.get("FirstName");
			  String lastName = row.get("LastName");
			  String age = row.get("Age");
			  
			  System.out.print("First name is:"+firstName+" Last Name is:"+lastName+" Age is:"+age);
			  System.out.println();
			  
		  }


		
	}
	
	
	@And("Click on Create Account Button")
	public void clickOnCreateAccountButton() {
		System.out.println("Clickedon create Account button");
	}
	
	@Then("Account with Nominee should get created")
	public void validateIfAccountIsCreatedOrNot() {
		System.out.println("Account is created with nominee details.");
	}

}
