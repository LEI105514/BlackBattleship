package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da página do jogo Batalha Naval em papergames.io.
 * Cenário UserStoryTest2: iniciar um jogo contra o robot.
 * Contém apenas localizadores e operações; as asserções ficam na classe de testes.
 */
public class UserStory2 {

    private static final String URL = "https://papergames.io/en/battleship";

    // Localizadores (gravados no Selenium IDE ou vistos no ecrã)
    private static final By BOTAO_JOGAR_VS_ROBOT = By.cssSelector(".w-100:nth-child(2) > .btn");
    private static final By BOTAO_COOKIES = By.xpath(
            "//button[contains(.,'Accept') or contains(.,'Agree') or contains(.,'Consent') "
                    + "or contains(.,'Aceitar')]");
    private static final By CAMPO_NICKNAME = By.cssSelector("input[placeholder='Nickname']");
    private static final By BOTAO_CONFIRMAR_NICKNAME =
            By.xpath("//button[normalize-space()='Continue']");

    private final WebDriver driver;
    private final WebDriverWait espera;

    /**
     * Cria a Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página inicial do jogo Batalha Naval. */
    public void abrirSite() {
        driver.get(URL);
        pausa(1500);
    }

    /** Aceita o banner de cookies, caso apareça. */
    public void aceitarCookiesSeExistirem() {
        try {
            WebDriverWait esperaCurta = new WebDriverWait(driver, Duration.ofSeconds(5));
            clicarSeguro(esperaCurta.until(ExpectedConditions.elementToBeClickable(BOTAO_COOKIES)));
            pausa(500);
        } catch (TimeoutException e) {
            // banner não apareceu: segue em frente
        }
    }

    /** Maximiza a janela para evitar o layout de telemóvel. */
    public void ajustarJanela() {
        driver.manage().window().maximize();
        pausa(500);
    }

    /**
     * Indica se o botão de jogar contra o robot está visível.
     *
     * @return true se o botão estiver visível
     */
    public boolean botaoRobotVisivel() {
        return espera.until(ExpectedConditions.visibilityOfElementLocated(BOTAO_JOGAR_VS_ROBOT))
                .isDisplayed();
    }

    /** Passa o rato sobre o botão e carrega nele para iniciar o jogo contra o robot. */
    public void iniciarJogoContraRobot() {
        WebElement botao = espera.until(ExpectedConditions.elementToBeClickable(BOTAO_JOGAR_VS_ROBOT));
        new Actions(driver).moveToElement(botao).perform();
        pausa(600);
        clicarSeguro(botao);
        pausa(800);
    }

    /**
     * Preenche o nickname se o site o pedir (browser novo, sem sessão guardada)
     * e carrega em "Continue". Se o ecrã não aparecer, não faz nada.
     *
     * @param nome nickname a utilizar
     */
    public void definirNicknameSeNecessario(String nome) {
        try {
            WebDriverWait esperaCurta = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement campo = esperaCurta.until(
                    ExpectedConditions.visibilityOfElementLocated(CAMPO_NICKNAME));
            campo.click();
            campo.clear();
            campo.sendKeys(nome);
            pausa(500);

            WebElement continuar = espera.until(
                    ExpectedConditions.elementToBeClickable(BOTAO_CONFIRMAR_NICKNAME));
            continuar.click();

            // espera que o diálogo desapareça
            espera.until(ExpectedConditions.invisibilityOfElementLocated(CAMPO_NICKNAME));
            pausa(800);
        } catch (TimeoutException e) {
            // ecrã de nickname não apareceu: segue em frente
        }
    }

    /**
     * Indica se o jogo arrancou, ou seja, se o menu com o botão
     * "Play vs robot" deixou de estar visível.
     *
     * @return true se o menu desapareceu dentro do tempo de espera
     */
    public boolean jogoIniciado() {
        try {
            return espera.until(ExpectedConditions.invisibilityOfElementLocated(BOTAO_JOGAR_VS_ROBOT));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Faz scroll até ao elemento e clica; se algo o tapar, clica por JavaScript.
     *
     * @param elemento elemento a clicar
     */
    private void clicarSeguro(WebElement elemento) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", elemento);
        pausa(400);
        try {
            elemento.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
        }
    }

    /**
     * Pausa curta para simular o ritmo de um utilizador humano.
     *
     * @param ms duração da pausa em milissegundos
     */
    protected void pausa(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}