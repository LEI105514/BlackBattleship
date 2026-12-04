package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.or;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.logevents.SelenideLogger.addListener;
import static com.codeborne.selenide.logevents.SelenideLogger.removeListener;

/**
 * Teste de aceitacao US6: consultar as partidas do ranking, usando Selenide.
 *
 * @author Afonso Carolo - LEI-99917
 */
@Feature("Battleship - testes de aceitacao")
public class SelenideUserStoryTest6 {
    private static final String BASE_URL = "https://papergames.io/en/battleship";

    /** Abre a pagina inicial e ativa o relatorio Allure. */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1353x900";
        Configuration.timeout = 15000;
        addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
        open(BASE_URL);
    }

    /** Encerra o navegador e o listener Allure. */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
        removeListener("allure");
    }

    /** Abre o ranking e verifica a ativacao do separador Matches. */
    @Test
    @Story("US6 - Consultar jogos do ranking")
    @Description("Abrir o ranking diario, selecionar Matches e verificar o separador ativo.")
    public void shouldOpenRankingMatches() {
        $(By.linkText("See all")).shouldBe(visible).click();
        SelenideElement matches = $(By.xpath("//a[.//*[normalize-space()='Matches']]"))
                .shouldBe(visible);
        matches.click();
        matches.shouldHave(or("separador Matches selecionado",
                attribute("aria-selected", "true"),
                cssClass("mdc-tab--active"),
                cssClass("mat-mdc-tab-link-active")));
    }
}
