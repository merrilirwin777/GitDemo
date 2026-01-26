package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartStepDefinition {

	@Given("The user is on the product page")
	public void user_on_product_page() {
		
		System.out.println("The user should be on the product page - done my gitX");
	}
	
	
	@When("The user clicks on the cart button")
	public void user_clicks_cartIcon() {
		
		System.out.println("This is new develop branch created for asian archetech by asian the asian guy");
	}
	
	@Then("The user is on the cart page")
	public void user_on_cartpage() {
		
		System.out.println("This change is done in develop branch created for asian archetech by American guy");
	}
}
