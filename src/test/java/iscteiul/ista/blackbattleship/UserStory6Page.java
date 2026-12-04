package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Página-objeto da US6: consultar o separador Matches da classificação.
 *
 * @author Afonso Carolo - LEI-99917
 */
public class UserStory6Page {
    private static final String URL = "https://papergames.io/en/battleship";
    private static final By MATCHES = By.xpath("//a[.//*[normalize-space()='Matches']]");
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Inicializa a página-objeto. */
    public UserStory6Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre o Battleship. */
    public void open() {
        driver.get(URL);
    }

    /** Abre o ranking diário. */
    public void openRanking() {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("See all"))).click();
    }

    /** Clica no separador Matches do ranking. */
    public void openMatches() {
        wait.until(ExpectedConditions.elementToBeClickable(MATCHES)).click();
    }

    /** Verifica se o separador Matches está selecionado. */
    public boolean isMatchesSelected() {
        return wait.until(d -> {
            List<WebElement> matches = d.findElements(MATCHES);
            if (matches.isEmpty()) return false;
            WebElement tab = matches.get(0);
            String className = tab.getAttribute("class");
            return "true".equals(tab.getAttribute("aria-selected"))
                    || (className != null && (className.contains("mdc-tab--active")
                    || className.contains("mat-mdc-tab-link-active")));
        });
    }
}
