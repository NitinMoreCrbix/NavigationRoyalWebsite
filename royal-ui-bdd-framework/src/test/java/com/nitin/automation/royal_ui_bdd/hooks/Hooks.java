package com.nitin.automation.royal_ui_bdd.hooks;

import com.nitin.automation.royal_ui_bdd.factory.DriverFactory;
import com.nitin.automation.royal_ui_bdd.utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setup() {
        DriverFactory.initDriver();
        DriverFactory.getDriver().get(ConfigReader.get("url"));
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
