package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US7: convidar um amigo.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStoryTest7 {
    private WebDriver driver;
    private UserStory7Page page;

    /** Inicializa o Chrome e a página-objeto. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1353, 900));
        page = new UserStory7Page(driver);
        page.open();
    }

    /** Fecha o Chrome após o teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    /** Verifica que é disponibilizado um convite para partilhar. */
    @Test
    public void shouldCreateFriendInvitation() {
        page.createFriendInvitation("Afonso99917" + (System.currentTimeMillis() % 10000));
        assertTrue(page.isInviteVisible(), "Deve ser apresentado um link para convidar um amigo.");
    }
}
