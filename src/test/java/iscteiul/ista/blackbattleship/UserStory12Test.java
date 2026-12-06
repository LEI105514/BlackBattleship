package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobjects.UserStory12;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta para a user story 12:
 * "Como jogador, quero consultar a política de privacidade para saber como os meus dados
 * são tratados".
 */
class UserStory12Test {

    private WebDriver driver;
    private UserStory12 pagina;

    /** Inicializa o browser e a Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory12(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Abre o site, clica na ligação da política de privacidade e verifica a página aberta. */
    @Test
    void devePermitirConsultarPoliticaDePrivacidade() {
        pagina.abrirPaginaDoJogo();
        pagina.clicarLigacaoPoliticaDePrivacidade();
        assertTrue(pagina.urlContem("/blog/privacy-policy"));
    }
}
