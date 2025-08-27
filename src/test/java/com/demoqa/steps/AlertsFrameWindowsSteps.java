package com.demoqa.steps;

import com.demoqa.context.TestContext;
import com.demoqa.pages.AlertsFrameWindowsPage;
import io.cucumber.java.en.Then;

public class AlertsFrameWindowsSteps {

    private final AlertsFrameWindowsPage alerts;

    public AlertsFrameWindowsSteps(TestContext context) {
        this.alerts = context.getPageObjectManager().alertsFrameWindows();
    }

    @Then("clico na opção de browser windows")
    public void pagina_alerts_exibida() {
        alerts.waitForPage();
        alerts.documentBodySyleZoom();
        alerts.goToOptionMenuBrowserWindows();
    }

    @Then("verifico que a nova janela foi aberta")
    public void abrir_validar_janela(){
        alerts.goToWindows();
        alerts.validateWindows();
    }

    @Then("fecho a janela")
    public void fechar_janela(){
        alerts.closeWindows();
    }

}
