package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobjects.UserStory11;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta para a user story 11:
 * "Como jogador, quero consultar os Termos e Condições para conhecer as regras de
 * utilização do site".
 */
class UserStory11Test {

    private WebDriver driver;
    private UserStory11 pagina;

    /** Inicializa o browser e a Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory11(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Abre o site, clica na ligação dos Termos e Condições e verifica a página aberta. */
    @Test
    void devePermitirConsultarTermosECondicoes() {
        pagina.abrirPaginaDoJogo();
        pagina.clicarLigacaoTermosECondicoes();
        assertTrue(pagina.urlContem("/blog/terms-conditions"));
    }
}
