package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Página-objeto da US8: aceder ao formulário de criação de torneios.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStory8Page {
    private static final String URL = "https://papergames.io/en/battleship";
    private static final By CREATE_TOURNAMENT = By.xpath(
            "//*[self::a or self::button][contains(normalize-space(.),'Create tournament')]");
    private static final By NICKNAME = By.cssSelector("input[placeholder='Nickname']");
    private static final By CONTINUE = By.xpath(
            "//button[contains(normalize-space(.),'Continue')]");
    private static final By HEADING = By.xpath(
            "//h1[contains(normalize-space(.),'Tournament creation')]");
    private static final By NAME_LABEL = By.xpath(
            "//*[self::label or self::div or self::span][normalize-space(.)='Tournament name']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Inicializa a página-objeto. */
    public UserStory8Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página inicial do jogo. */
    public void open() {
        driver.get(URL);
    }

    /** Seleciona a opção Create tournament. */
    public void openTournamentForm() {
        wait.until(ExpectedConditions.elementToBeClickable(CREATE_TOURNAMENT)).click();
        // Dependendo da sessão, o site pode pedir primeiro um nickname.
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(HEADING),
                ExpectedConditions.visibilityOfElementLocated(NICKNAME)));
        for (org.openqa.selenium.WebElement field : driver.findElements(NICKNAME)) {
            if (field.isDisplayed()) {
                field.sendKeys("Afonso99917" + (System.currentTimeMillis() % 10000));
                wait.until(ExpectedConditions.elementToBeClickable(CONTINUE)).click();
                break;
            }
        }
    }

    /** Verifica o título e o campo de nome do formulário. */
    public boolean isTournamentFormVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HEADING)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(NAME_LABEL)).isDisplayed();
    }
}
