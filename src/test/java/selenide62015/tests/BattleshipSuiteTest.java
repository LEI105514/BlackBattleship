package selenide62015.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import selenide62015.pages.BattleshipPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

/**
 * Suite de testes de aceitação com Selenide para as user stories 9 a 12 (definições,
 * planos Plus, Termos e Condições e política de privacidade). Os resultados são
 * enviados para o Allure através do listener {@link AllureSelenide}.
 */
class BattleshipSuiteTest {

    private BattleshipPage pagina;

    /** Configura o browser e liga o Allure ao Selenide. */
    @BeforeAll
    static void configurar() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "718x654";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    /** Desliga o listener do Allure no fim da suite. */
    @AfterAll
    static void terminar() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    /** Abre a página do jogo antes de cada teste. */
    @BeforeEach
    void abrirPagina() {
        pagina = page(BattleshipPage.class);
        pagina.abrir();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void fecharBrowser() {
        closeWebDriver();
    }

    /** US9: abrir as definições do jogo. */
    @Test
    void devePermitirAbrirDefinicoes() {
        pagina.clicarBotaoDefinicoes();
        pagina.painelDefinicoes().shouldBe(visible);
    }

    /** US10: consultar os planos Plus. */
    @Test
    void devePermitirConsultarPlanosPlus() {
        pagina.clicarLigacaoPlanosPlus();
        webdriver().shouldHave(urlContaining("/pricing/plus"));
    }

    /** US11: consultar os Termos e Condições. */
    @Test
    void devePermitirConsultarTermosECondicoes() {
        pagina.clicarLigacaoTermosECondicoes();
        webdriver().shouldHave(urlContaining("/blog/terms-conditions"));
    }

    /** US12: consultar a política de privacidade. */
    @Test
    void devePermitirConsultarPoliticaDePrivacidade() {
        pagina.clicarLigacaoPoliticaDePrivacidade();
        webdriver().shouldHave(urlContaining("/blog/privacy-policy"));
    }
}
