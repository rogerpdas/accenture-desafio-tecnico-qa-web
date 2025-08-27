package com.demoqa.steps;

import com.demoqa.context.TestContext;
import com.demoqa.pages.WidgetsPage;
import io.cucumber.java.pt.Entao;

import static org.testng.Assert.assertTrue;

public class WidgetsSteps {

    private final WidgetsPage widgets;

    public WidgetsSteps(TestContext context) {
        this.widgets = context.getPageObjectManager().widgets();
    }

    @Entao("a página Widgets é exibida")
    public void pagina_widgets_exibida() {
        widgets.waitForPage();
        widgets.documentBodySyleZoom();
        widgets.scrollHalfPage();
        widgets.goToOptionMenuProgressBar();
    }

    @Entao("inicio a barra de progresso até um valor proximo de 25%")
    public void iniciando_barra_progresso_validacoes(){
        int vlPorcentProgressBar =  widgets.verifyStatusProgressBar();
        assertTrue(vlPorcentProgressBar <= 25, "O valor atual (" + vlPorcentProgressBar + ") não é menor que " + 25+" porcento na barra de progressao");
    }

    @Entao("inicio a barra de progresso até completar 100% para resetar o comportamento")
    public void aguardando_concluir_progresso(){
        widgets.verifyStatusProgressBarStartFullPorcent();
    }






}
