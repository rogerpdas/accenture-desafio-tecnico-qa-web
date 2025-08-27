# language: pt

@regressivo
Funcionalidade: Navegar para Alerts, Frame & Windows
  Cenário: Abrir a página Alerts, Frame & Windows a partir da Home
    Dado que estou na Home do DemoQA
    Quando eu navego para Alerts, Frame & Windows
    E clico na opção de browser windows
    Então verifico que a nova janela foi aberta
    E fecho a janela
