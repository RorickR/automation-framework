package com.rorick.ui.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.rorick.ui.driver.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BrowserNavigationSteps {

	public WebDriver driver() {
		return DriverFactory.getDriver();	
	}

@Given("I am on the LeafGround dashboard")
public void i_am_on_the_leaf_ground_dashboard() {
    // Write code here that turns the phrase above into concrete actions
	//String title = driver().getTitle();
	//Assert.assertTrue( title.toLowerCase().contains(""),);
	
	}

@When("I navigate via left menu {string} -> {string}")
public void i_navigate_via_left_menu(String string, String string2) {
    // Write code here that turns the phrase above into concrete actions
	}

@Then("I should land on {string} page")
public void i_should_land_on_page(String string) {
    // Write code here that turns the phrase above into concrete actions
    }

@Then("I trigger an alert and accept it")
public void i_trigger_an_alert_and_accept_it() {
    // Write code here that turns the phrase above into concrete actions
    }

@Then("I switch to a frame and verify an element inside frame is visible")
public void i_switch_to_a_frame_and_verify_an_element_inside_frame_is_visible() {
    // Write code here that turns the phrase above into concrete actions
    }

@Then("I open a new window and switch back to the parent window")
public void i_open_a_new_window_and_switch_back_to_the_parent_window() {
    // Write code here that turns the phrase above into concrete actions
    }

@Then("I perform a drag and drop action")
public void i_perform_a_drag_and_drop_action() {
    // Write code here that turns the phrase above into concrete actions
    }

}
