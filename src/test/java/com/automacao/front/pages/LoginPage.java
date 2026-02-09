package com.automacao.front.pages;

import com.automacao.front.factory.DriverFactory;
import com.automacao.front.utils.ConfigReader;
import com.automacao.front.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class LoginPage {

    // Construtor

    private ElementUtils utils;
    private WebDriver driver;

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
        utils = new ElementUtils(driver);
    }

    // fim Construtor

    // Elementos

    private By BTNSupplier = By.xpath("//div[1]/div[1]/div[3]/button[2]");
    private By BTNCustomer = By.xpath("//div[1]/div[1]/div[3]/button[1]");
    private By InputEmail = By.xpath("//div[1]//div[1]//div/span/span/input");
    private By InputSenha = By.xpath("//div[1]//span[2]/input");
    private By BTNEnter = By.xpath("//div[3]/button");
    private By DropdownCompany = By.xpath("//div[3]//div/button");
    private By OpcaoMoveOnDevs = By.xpath("//div/div/div/ul/li[1]");
    private By MenuLateral = By.xpath("//body/div[1]/div/div/div[1]");

    // fim Elementos

    // Metodos

    public void acessarSite() throws InterruptedException {
        String url = ConfigReader.get("url.base");
        driver.get(url);
        Thread.sleep(1000);
    }

    public void ClickBtnSupplier() throws InterruptedException {
        utils.click(BTNSupplier);
        Thread.sleep(1000);
    }

    public void clickBtnCustomer() throws InterruptedException {
        utils.click(BTNCustomer);
        Thread.sleep(1000);
    }

    public void preencherUsuario(String usuario) throws InterruptedException {
        utils.sendKeys(InputEmail, usuario);
        Thread.sleep(1000);
    }

    public void preencherSenha(String senha) throws InterruptedException {
        utils.sendKeys(InputSenha, senha);
        Thread.sleep(1000);
    }

    public void clickBtnEnter() throws InterruptedException {
        utils.click(BTNEnter);
        Thread.sleep(1000);
    }

    public void ClickDropdown() throws InterruptedException {
        utils.click(DropdownCompany);
        Thread.sleep(1000);
    }

    public void ClickMoveOnDevsDropdown() throws InterruptedException {
        utils.click(OpcaoMoveOnDevs);
        Thread.sleep(1000);
    }
    // fim Metodos

    // Asserts

    public void validarUrl(String urlEsperada) {
        String urlAtual = driver.getCurrentUrl();
        assertEquals("A URL está incorreta!", urlEsperada, urlAtual);
    }

    public void validarMenuVisivel() {
        WebElement elemento = driver.findElement(MenuLateral);
        assertTrue("O item do menu lateral não está visível!", elemento.isDisplayed());
    }
    // fim Asserts
}
