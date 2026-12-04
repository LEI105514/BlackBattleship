package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US8: abrir a criação de torneios.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStoryTest8 {
    private WebDriver driver;
    private UserStory8Page page;

    /** Inicializa um navegador Chrome. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1353, 900));
        page = new UserStory8Page(driver);
        page.open();
    }

    /** Termina a sessão de Selenium. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    /** Verifica que é apresentado o formulário de torneio. */
    @Test
    public void shouldOpenCreateTournamentForm() {
        page.openTournamentForm();
        assertTrue(page.isTournamentFormVisible(), "O formulário de torneio deve aparecer.");
    }
}
