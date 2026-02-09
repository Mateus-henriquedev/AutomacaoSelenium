🧪 Automação Front-end - BTO.Now

Projeto de automação de testes web utilizando Selenium + Java + Cucumber (BDD) + POM, com gerenciamento de dependências via Maven.

🚀 Tecnologias Utilizadas

☕ Java 11+

🌐 Selenium WebDriver

🥒 Cucumber (BDD)

🧱 Page Object Model (POM)

🧩 JUnit

📦 Maven

🔧 WebDriverManager

📁 Estrutura do Projeto

factory      → Gerenciamento do WebDriver
 hooks       → Ações antes/depois dos testes
pages        → Page Objects (POM)
runners      → Classe que executa os testes
utils        → Métodos auxiliares
features   → Arquivos .feature (BDD)

🧠 Padrões Utilizados
✅ Page Object Model (POM)

Cada página do sistema possui uma classe responsável por seus elementos e ações.

✅ BDD com Cucumber

Os testes são escritos em linguagem natural usando Gherkin:

Funcionalidade: Login

Cenário: Login com sucesso
Dado que o usuário acessa a página de login
Quando ele informa usuário e senha válidos
Então ele deve ser redirecionado para a home

⚙️ Como Executar os Testes
▶️ Via IntelliJ / Eclipse

Acesse a classe em:

com.automacao.front.runners.TestRunner


Execute como JUnit Test

▶️ Via Maven (Terminal)
mvn clean test

🌍 Navegadores Suportados

O projeto usa WebDriverManager, então o driver é baixado automaticamente.

Atualmente configurado para:

Google Chrome

(Pode ser adaptado para Firefox, Edge, etc.)

🧩 Exemplo de Page Object
public class LoginPage {

    private WebDriver driver;

    @FindBy(id = "username")
    private WebElement campoUsuario;

    @FindBy(id = "password")
    private WebElement campoSenha;

    @FindBy(id = "loginButton")
    private WebElement botaoLogin;

    public void fazerLogin(String usuario, String senha) {
        campoUsuario.sendKeys(usuario);
        campoSenha.sendKeys(senha);
        botaoLogin.click();
    }
}

🪝 Hooks (Before/After)

Responsáveis por abrir e fechar o navegador automaticamente antes e depois dos cenários.

@Before
public void iniciar() {
DriverFactory.iniciarDriver();
}

@After
public void finalizar() {
DriverFactory.fecharDriver();
}