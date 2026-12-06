package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object da página do jogo Batalha Naval em papergames.io.
 * Cenário UserStoryTest9: abrir as definições do jogo.
 * Contém apenas localizadores e operações; as asserções ficam na classe de testes.
 */
public class UserStory9 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final By BOTAO_DEFINICOES = By.cssSelector("app-settings-menu button");
    private static final By PAINEL_DEFINICOES = By.cssSelector("app-settings-dialog");

    private final WebDriver driver;
    private final WebDriverWait espera;

    /**
     * Cria a Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do jogo e define o tamanho da janela. */
    public void abrirPaginaDoJogo() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(718, 654));
    }

    /**
     * Clica no botão de definições que estiver visível, por JavaScript, para evitar que
     * um elemento sobreposto intercete o clique. A página tem uma versão do botão por
     * tamanho de ecrã, por isso escolhe-se a que está visível.
     */
    public void clicarBotaoDefinicoes() {
        espera.until(ExpectedConditions.presenceOfElementLocated(BOTAO_DEFINICOES));
        List<WebElement> botoes = driver.findElements(BOTAO_DEFINICOES);
        WebElement escolhido = botoes.get(0);
        for (WebElement botao : botoes) {
            if (botao.isDisplayed()) {
                escolhido = botao;
                break;
            }
        }
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", escolhido);
    }

    /**
     * Espera que o painel de definições fique visível.
     *
     * @return true se o painel de definições for apresentado dentro do tempo de espera
     */
    public boolean painelDeDefinicoesVisivel() {
        return espera.until(ExpectedConditions.visibilityOfElementLocated(PAINEL_DEFINICOES))
                .isDisplayed();
    }
}
