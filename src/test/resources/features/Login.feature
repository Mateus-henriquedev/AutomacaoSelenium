# language: pt

@teste
Funcionalidade: Acessar o portal BTO.Now

  Cenário: Usuário acessa o portal com sucesso

    Dado que acesso o site BTO.Now
    Quando clico no botao I am a supplier
    E preencho o usuario e a senha
    Então devo acessar o portal BTO.Now com sucesso

