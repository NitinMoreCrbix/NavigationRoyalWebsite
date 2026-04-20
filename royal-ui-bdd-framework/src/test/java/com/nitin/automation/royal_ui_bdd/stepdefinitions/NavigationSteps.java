package com.nitin.automation.royal_ui_bdd.stepdefinitions;

import com.nitin.automation.royal_ui_bdd.factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class NavigationSteps {

    @Given("user opens the homepage")
    public void openHomePage() {
        // handled in hooks
    }

    @Then("page title should be displayed")
    public void verifyTitle() {
        System.out.println(DriverFactory.getDriver().getTitle());
    }
}
