package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Página-objeto da US7: obter um convite para jogar com um amigo.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStory7Page {
    private static final String URL = "https://papergames.io/en/battleship";
    private static final By FRIEND_BUTTON = By.xpath(
            "//button[contains(normalize-space(.),'Play with a friend')]");
    private static final By NICKNAME = By.cssSelector("input[placeholder='Nickname']");
    private static final By CONTINUE = By.xpath(
            "//button[contains(normalize-space(.),'Continue')]");
    private static final By INVITE = By.xpath(
            "//*[contains(text(),'Share this link with a friend')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Inicializa a página-objeto. */
    public UserStory7Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página inicial do Battleship. */
    public void open() {
        driver.get(URL);
    }

    /**
     * Inicia uma partida privada e introduz o nickname quando solicitado.
     * A aplicação pode já ter identificado o utilizador e dispensar esse passo.
     */
    public void createFriendInvitation(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(FRIEND_BUTTON)).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(NICKNAME),
                ExpectedConditions.visibilityOfElementLocated(INVITE)));

        for (WebElement field : driver.findElements(NICKNAME)) {
            if (field.isDisplayed()) {
                field.clear();
                field.sendKeys(nickname);
                wait.until(ExpectedConditions.elementToBeClickable(CONTINUE)).click();
                break;
            }
        }
    }

    /** Verifica a presença do convite para partilha. */
    public boolean isInviteVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(INVITE)).isDisplayed();
    }
}
