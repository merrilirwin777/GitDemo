package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Pages.DriverFactory;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition {

	WebDriver driver;
	LoginPage login;

	@Given("User is on login page")
	public void user_is_on_login_page() {

		driver = DriverFactory.getChromeDriver();
		driver.get("https://www.saucedemo.com/");
	}

	@When("User enters valid {string} and {string} And Clicks on Login button")
	public void user_enters_valid_username_and_password(String username, String password) {

		login = new LoginPage(driver);
		login.login(username, password);
		System.out.println("Here the multiple login is made - i am gitdemo");
	}
	
	@When("User enters valid username and password And Clicks on Login button")
	public void user_enters_valid_username_and_password() {

		login = new LoginPage(driver);
		login.login("standard_user","secret_sauce");
		System.out.println("Here the single login is made - i am gitMavenX");
	}

	@Then("User should be navigated to home page")
	public void user_should_be_navigated_to_home_page() {

		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
		DriverFactory.quitDriver();  
	}

}
