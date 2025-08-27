# language: pt

@regressivo
Funcionalidade: Navegar para Widgets
  Cenário: Abrir a página Widgets a partir da Home
    Dado que estou na Home do DemoQA
    Quando eu navego para Widgets
    E a página Widgets é exibida
    E inicio a barra de progresso até um valor proximo de 25%
    Então inicio a barra de progresso até completar 100% para resetar o comportamento
