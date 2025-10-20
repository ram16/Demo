package stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import utils.DriverManager;

public class Hooks {

    @Before
    public void setUp() {
        DriverManager.getDriver(); // ensures driver is initialized
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver(); // quits driver after scenario
    }
}
