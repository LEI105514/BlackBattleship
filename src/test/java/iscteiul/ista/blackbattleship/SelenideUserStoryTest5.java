package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.url;
import static com.codeborne.selenide.logevents.SelenideLogger.addListener;
import static com.codeborne.selenide.logevents.SelenideLogger.removeListener;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitacao US5: consultar o ranking diario, usando Selenide.
 *
 * @author Afonso Carolo - LEI-99917
 */
@Feature("Battleship - testes de aceitacao")
public class SelenideUserStoryTest5 {
    private static final String BASE_URL = "https://papergames.io/en/battleship";

    /** Abre a pagina do Battleship e ativa o relatorio Allure. */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1353x900";
        Configuration.timeout = 15000;
        addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
        open(BASE_URL);
    }

    /** Fecha o navegador e remove o listener Allure. */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
        removeListener("allure");
    }

    /** Verifica que a classificacao diaria e apresentada ao clicar em See all. */
    @Test
    @Story("US5 - Consultar classificacao diaria")
    @Description("Abrir Battleship, selecionar See all e confirmar que o ranking e apresentado.")
    public void shouldOpenDailyRanking() {
        $(By.linkText("See all")).shouldBe(visible).click();
        $(By.xpath("//a[.//*[normalize-space()='Overview']]")).shouldBe(visible);
        assertTrue(url().contains("/t/"), "O ranking diario deve ser aberto.");
    }
}
