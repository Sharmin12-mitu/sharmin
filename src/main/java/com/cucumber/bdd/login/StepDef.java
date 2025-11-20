package com.cucumber.bdd.login;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	WebDriver driver;
	
	//shortcut import= Ctrl+Shift+O

	@Given("Open any browser") 
	public void open_any_browser() {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize(); 		
		}//end code


	@Given("Go to application with link")
	public void go_to_application_with_link() {
		driver.get("file:///C:/Users/sharmin%20Rahman/Desktop/QA%20Class/qa_online%20Banking%20monthly_yearly%20statement%20-bug%20practice.html")
	}

	@When("put valid user")
	public void put_valid_user() {
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("Batch44");
	}

	@When("put valid password")
	public void put_valid_password() {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("student123@");

	}

	@When("click login button")
	public void click_login_button() {
		driver.findElement(By.xpath("//*[@value='Login']")).click();

		
	}

	@Then("login should pass & logout button should there")
	public void login_should_pass_logout_button_should_there() {
		Boolean logoutBtnStatus=driver.findElement(By.xpath("//*[@id='logoutButton']")).
		System.out.println("Log out btn is display="+logoutBtnStatus);

	}

	@When("put invalid user")
	public void put_invalid_user() {
	}

	@When("put invalid password")
	public void put_invalid_password() {
	}

	@Then("login should failed & no logout button  there")
	public void login_should_failed_no_logout_button_there() {
	}

	@When("put null user")
	public void put_null_user() {
	}

	@When("put null password")
	public void put_null_password() {
	}

	
	
	
}
