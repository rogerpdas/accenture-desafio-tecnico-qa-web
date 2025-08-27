package com.demoqa.steps;

import com.demoqa.context.TestContext;
import com.demoqa.core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp() {
        // Ensure driver is created for this scenario/thread
        context.setDriver(DriverFactory.createDriver());
    }

    @After
    public void tearDown() {
        context.cleanup();
    }
}
