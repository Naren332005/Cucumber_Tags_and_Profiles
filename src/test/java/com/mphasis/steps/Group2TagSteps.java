package com.mphasis.steps;




	import com.mphasis.utils.DriverFactory;
	import io.cucumber.java.After;
	import io.cucumber.java.Before;
	import io.cucumber.java.en.Given;
	import io.cucumber.java.en.Then;
	import org.testng.Assert;

	/**
	 * Very small step file only for tags/profile demo.
	 * We intentionally keep it simple so trainees focus on filtering concept.
	 */
	public class Group2TagSteps {

	    private static final String BASE_URL = "https://the-internet.herokuapp.com";

	    @Before
	    public void beforeScenario() {
	        DriverFactory.initDriver();
	    }

	    @After
	    public void afterScenario() {
	        DriverFactory.quitDriver();
	    }

	    @Given("I open the login page for tags demo")
	    public void i_open_the_login_page_for_tags_demo() {
	        DriverFactory.getDriver().get(BASE_URL + "/login");
	    }

	    @Given("I open the dropdown page for tags demo")
	    public void i_open_the_dropdown_page_for_tags_demo() {
	        DriverFactory.getDriver().get(BASE_URL + "/dropdown");
	    }

	    @Given("I open the checkboxes page for tags demo")
	    public void i_open_the_checkboxes_page_for_tags_demo() {
	        DriverFactory.getDriver().get(BASE_URL + "/checkboxes");
	    }

	    @Then("the page title should be {string}")
	    public void the_page_title_should_be(String expectedTitle) {
	        String actualTitle = DriverFactory.getDriver().getTitle();
	        Assert.assertEquals(actualTitle, expectedTitle, "Page title mismatch");
	    }
	}

