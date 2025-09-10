package stepdefnition;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pagepkh.cucumberpage;


public class loginsteps {
	ChromeDriver driver;
	cucumberpage page;
	
	
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
	}

	@Given("user is on login page")
	public void user_is_on_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");	
	    
	}

	@When("user enters username and password")
	public void user_enters_username_and_password() {
	    // Wrte code here that turns the phrase above into concrete actions
		cucumberpage page=new cucumberpage(driver);
		page.setvalues("roshna","rjhjs");
		
	}

	@And("click login button")
	public void click_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	    page.click();
	}

	@Then("user logins successfully")
	public void user_logins_successfully() {
	    Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/","valid login");
	    
	}




}
