package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da página do jogo Batalha Naval em papergames.io.
 * Cenário UserStoryTest12: consultar a política de privacidade.
 * Contém apenas localizadores e operações; as asserções ficam na classe de testes.
 */
public class UserStory12 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final By LIGACAO_PRIVACIDADE = By.linkText("Privacy");

    private final WebDriver driver;
    private final WebDriverWait espera;

    /**
     * Cria a Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory12(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do jogo e define o tamanho da janela. */
    public void abrirPaginaDoJogo() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(718, 654));
    }

    /**
     * Centra a ligação da política de privacidade no ecrã e clica nela por JavaScript,
     * para evitar que um anúncio sobreposto intercete o clique.
     */
    public void clicarLigacaoPoliticaDePrivacidade() {
        WebElement ligacao = espera.until(
                ExpectedConditions.presenceOfElementLocated(LIGACAO_PRIVACIDADE));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", ligacao);
    }

    /**
     * Espera que o endereço da página contenha o fragmento indicado.
     *
     * @param fragmento texto que o URL deve conter
     * @return true se o URL passar a conter o fragmento dentro do tempo de espera
     */
    public boolean urlContem(String fragmento) {
        return espera.until(ExpectedConditions.urlContains(fragmento));
    }
}
