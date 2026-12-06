package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobjects.UserStory9;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta para a user story 9:
 * "Como jogador, quero abrir as definições do jogo para ajustar a minha experiência".
 */
class UserStory9Test {

    private WebDriver driver;
    private UserStory9 pagina;

    /** Inicializa o browser e a Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory9(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Abre o site, clica no botão de definições e verifica que o painel é apresentado. */
    @Test
    void devePermitirAbrirDefinicoes() {
        pagina.abrirPaginaDoJogo();
        pagina.clicarBotaoDefinicoes();
        assertTrue(pagina.painelDeDefinicoesVisivel());
    }
}
