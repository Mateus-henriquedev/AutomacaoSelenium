package com.automacao.front.steps;

import com.automacao.front.pages.LoginPage;
import com.automacao.front.utils.ConfigReader;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Dado("que acesso o site BTO.Now")
    public void que_acesso_o_site_bto_now() throws InterruptedException {
        loginPage.acessarSite();
    }

    @Quando("clico no botao I am a supplier")
    public void clico_no_botão() throws InterruptedException {
        loginPage.ClickBtnSupplier();
    }

    @Quando("preencho o usuario e a senha")
    public void preencho_o_usuário_e_a_senha() throws InterruptedException {
        loginPage.preencherUsuario(ConfigReader.get("user.admin"));
        loginPage.preencherSenha(ConfigReader.get("password.admin"));
        loginPage.clickBtnEnter();
    }

    @Então("devo acessar o portal BTO.Now com sucesso")
    public void devo_acessar_o_portal_bto_now_com_sucesso() throws InterruptedException {
        loginPage.ClickDropdown();
        loginPage.ClickMoveOnDevsDropdown();
        loginPage.validarMenuVisivel();
        loginPage.validarUrl("https://develop.btonow.com/supplier/pmo-office/apps");
    }
}
