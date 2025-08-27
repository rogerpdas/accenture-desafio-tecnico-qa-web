package com.demoqa.steps;

import com.demoqa.context.PageObjectManager;
import com.demoqa.context.TestContext;
import com.demoqa.pages.ElementsPage;
import io.cucumber.java.en.Then;

public class ElementsSteps {

    private final ElementsPage elements;

    public ElementsSteps(TestContext context) {
        this.elements = context.getPageObjectManager().elements();
    }

    @Then("a página Elements é exibida")
    public void pagina_elements_exibida() {
        elements.waitForPage();
    }
}
