package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US5: consultar o ranking diário.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStoryTest5 {
    private WebDriver driver;
    private UserStory5Page page;

    /** Prepara o navegador e a página-objeto antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1353, 900));
        page = new UserStory5Page(driver);
        page.open();
    }

    /** Fecha o navegador depois de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    /** Verifica que See all abre o ranking diário do Battleship. */
    @Test
    public void shouldOpenDailyRanking() {
        page.openRanking();
        assertTrue(page.isRankingVisible(), "A classificação diária deve ser apresentada.");
    }
}
