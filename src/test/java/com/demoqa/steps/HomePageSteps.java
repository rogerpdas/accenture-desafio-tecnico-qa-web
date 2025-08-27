package com.demoqa.steps;

import com.demoqa.context.PageObjectManager;
import com.demoqa.context.TestContext;
import com.demoqa.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class HomePageSteps {

    private final PageObjectManager pom;
    private final HomePage home;

    public HomePageSteps(TestContext context) {
        this.pom = context.getPageObjectManager();
        this.home = pom.home();
    }

    @Given("que estou na Home do DemoQA")
    public void estou_na_home() {
        home.open();
        home.documentBodySyleZoom();
        home.scrollHalfPage();

    }

    @When("eu navego para Elements")
    public void navego_para_elements() {
        home.goToElements();
    }

    @When("eu navego para Forms")
    public void navego_para_forms() {
        home.goToForms();
    }

    @When("eu navego para Alerts, Frame & Windows")
    public void navego_para_alerts_frame_windows() {
        home.goToAlertsFrameWindows();
    }

    @When("eu navego para Widgets")
    public void navego_para_widgets() {
        home.goToWidgets();
    }

    @When("eu navego para Interactions")
    public void navego_para_interactions() {
        home.goToInteractions();
    }
}
