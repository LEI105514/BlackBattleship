package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobjects.UserStory10;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta para a user story 10:
 * "Como jogador, quero consultar os planos Plus para conhecer as vantagens e os preços".
 */
class UserStory10Test {

    private WebDriver driver;
    private UserStory10 pagina;

    /** Inicializa o browser e a Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory10(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Abre o site, clica na ligação dos planos Plus e verifica a página aberta. */
    @Test
    void devePermitirConsultarPlanosPlus() {
        pagina.abrirPaginaDoJogo();
        pagina.clicarLigacaoPlanosPlus();
        assertTrue(pagina.urlContem("/pricing/plus"));
    }
}
