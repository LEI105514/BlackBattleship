package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Página-objeto da US5: consultar a classificação diária do Battleship.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStory5Page {
    private static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Inicializa os localizadores da página. */
    public UserStory5Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página inicial do jogo. */
    public void open() {
        driver.get(URL);
    }

    /** Seleciona o botão See all do ranking diário. */
    public void openRanking() {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("See all"))).click();
    }

    /** Verifica se a página do ranking foi apresentada. */
    public boolean isRankingVisible() {
        wait.until(ExpectedConditions.urlContains("/t/"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[.//*[normalize-space()='Overview']]"))).isDisplayed();
    }
}
