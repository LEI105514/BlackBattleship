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
 * Cenário UserStoryTest10: consultar os planos Plus.
 * Contém apenas localizadores e operações; as asserções ficam na classe de testes.
 */
public class UserStory10 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final By LIGACAO_PLANOS_PLUS = By.linkText("Remove ads");

    private final WebDriver driver;
    private final WebDriverWait espera;

    /**
     * Cria a Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do jogo e define o tamanho da janela. */
    public void abrirPaginaDoJogo() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(718, 654));
    }

    /**
     * Centra a ligação dos planos Plus no ecrã e clica nela por JavaScript, para
     * evitar que um anúncio sobreposto intercete o clique.
     */
    public void clicarLigacaoPlanosPlus() {
        WebElement ligacao = espera.until(
                ExpectedConditions.presenceOfElementLocated(LIGACAO_PLANOS_PLUS));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", ligacao);
    }

    /**
     * Devolve o endereço da página aberta no momento.
     *
     * @return URL atual do browser
     */
    public String obterUrlAtual() {
        return driver.getCurrentUrl();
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
