package com.demoqa.steps;

import com.demoqa.context.TestContext;
import com.demoqa.pages.InteractionsPage;
import io.cucumber.java.en.Then;

public class InteractionsSteps {

    private final InteractionsPage interactions;

    public InteractionsSteps(TestContext context) {
        this.interactions = context.getPageObjectManager().interactions();
    }

    @Then("a página Interactions é exibida")
    public void pagina_interactions_exibida() {
        interactions.waitForPage();
    }
}
