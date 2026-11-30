package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pageobjects.UserStory2;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta para a user story 2:
 * "Como jogador, quero iniciar um jogo contra o robot".
 */
class UserStory2Test {

    private WebDriver driver;
    private UserStory2 pagina;

    /** Inicializa o Firefox e a Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new FirefoxDriver();
        pagina = new UserStory2(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Abre o site, aceita cookies, carrega no botão de jogar contra o robot,
     * define o nickname e verifica que o jogo arrancou.
     */
    @Test
    void iniciarJogoContraRobot() {
        pagina.abrirSite();
        pagina.aceitarCookiesSeExistirem();
        pagina.ajustarJanela();

        assertTrue(pagina.botaoRobotVisivel(), "O botão de jogar contra o robot deve estar visível");

        pagina.iniciarJogoContraRobot();
        pagina.definirNicknameSeNecessario("A105514");

        assertTrue(pagina.jogoIniciado(), "O jogo deve arrancar depois de definir o nickname");
    }
}