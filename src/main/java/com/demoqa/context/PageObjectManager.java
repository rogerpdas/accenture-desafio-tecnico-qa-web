package com.demoqa.context;

import com.demoqa.pages.*;

public class PageObjectManager {

    private final TestContext context;

    private HomePage homePage;
    private ElementsPage elementsPage;
    private FormsPage formsPage;
    private AlertsFrameWindowsPage alertsFrameWindowsPage;
    private WidgetsPage widgetsPage;
    private InteractionsPage interactionsPage;

    public PageObjectManager(TestContext context) {
        this.context = context;
    }

    public HomePage home() {
        if (homePage == null) homePage = new HomePage(context.getDriver());
        return homePage;
    }

    public ElementsPage elements() {
        if (elementsPage == null) elementsPage = new ElementsPage(context.getDriver());
        return elementsPage;
    }

    public FormsPage forms() {
        if (formsPage == null) formsPage = new FormsPage(context.getDriver());
        return formsPage;
    }

    public AlertsFrameWindowsPage alertsFrameWindows() {
        if (alertsFrameWindowsPage == null) alertsFrameWindowsPage = new AlertsFrameWindowsPage(context.getDriver());
        return alertsFrameWindowsPage;
    }

    public WidgetsPage widgets() {
        if (widgetsPage == null) widgetsPage = new WidgetsPage(context.getDriver());
        return widgetsPage;
    }

    public InteractionsPage interactions() {
        if (interactionsPage == null) interactionsPage = new InteractionsPage(context.getDriver());
        return interactionsPage;
    }
}
