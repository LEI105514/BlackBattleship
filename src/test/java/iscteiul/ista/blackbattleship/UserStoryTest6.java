package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US6: consultar os jogos do ranking.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStoryTest6 {
    private WebDriver driver;
    private UserStory6Page page;

    /** Prepara um navegador independente para o teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1353, 900));
        page = new UserStory6Page(driver);
        page.open();
    }

    /** Encerra o navegador. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    /** Verifica que o separador Matches fica selecionado. */
    @Test
    public void shouldOpenRankingMatches() {
        page.openRanking();
        page.openMatches();
        assertTrue(page.isMatchesSelected(), "O separador Matches deve ficar selecionado.");
    }
}
