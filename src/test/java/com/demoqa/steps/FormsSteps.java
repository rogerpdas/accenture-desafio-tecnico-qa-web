package com.demoqa.steps;


import com.demoqa.context.TestContext;
import com.demoqa.pages.FormsPage;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;

public class FormsSteps {

    private final FormsPage forms;

    public FormsSteps(TestContext context) {
        this.forms = context.getPageObjectManager().forms();
    }

    @Entao("a página Forms é exibida")
    public void pagina_forms_exibida() {
        forms.waitForPage();
        forms.documentBodySyleZoom();
        forms.scrollHalfPage(4);
        forms.goToOptionMenuForm();
    }

    @E("preenchi o formulario com os dados cadastrais")
    public void preencher_formulario(){
        forms.selectRandomFirstNameLastNameEmail();
        forms.selectRandomNumberMobile();
        forms.selectRandomGender();
        forms.scrollHalfPage(4);
        forms.insertDateOfBirth();
        forms.insertSubjects();
        forms.selectCheckBoxHobbies();
        forms.scrollHalfPage(3);
        forms.selectStateAndCity();
        forms.insertCurrentAddress();
        forms.uploadTxt();
        forms.scrollHalfPage(2);
        forms.submitForm();

    }



}
