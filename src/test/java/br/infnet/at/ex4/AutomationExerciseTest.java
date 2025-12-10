package br.infnet.at.ex4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class AutomationExerciseTest {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/");

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test
    @DisplayName("TC01: Login Invalido")
    public void testLoginInvalido() throws IOException {
        homePage.goToLoginPage();

        loginPage.login("emailerrado@teste.com", "senhaerrada");

        String erro = loginPage.getErrorMessage();

        // Se falhar, tira print
        if (!erro.contains("incorrect")) {
            takeScreenshot("falha_login");
        }

        assertTrue(erro.contains("incorrect"), "Deveria mostrar mensagem de erro de credenciais.");
    }

    @Test
    @DisplayName("TC02: Iniciar Cadastro (Fluxo Parcial)")
    public void testInicioCadastro() {
        homePage.goToLoginPage();

        // Cria um email aleatório para não dar erro de "já existe"
        String email = "teste" + System.currentTimeMillis() + "@infnet.com";
        loginPage.startSignup("Aluno Infnet", email);

        // Verifica se foi para a página de detalhes da conta
        boolean naPaginaDeCadastro = driver.getCurrentUrl().contains("signup");
        assertTrue(naPaginaDeCadastro, "Deveria ter ido para a página de preenchimento de dados.");
    }

    private void takeScreenshot(String name) throws IOException {
        File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File("target/screenshots/" + name + ".png"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}