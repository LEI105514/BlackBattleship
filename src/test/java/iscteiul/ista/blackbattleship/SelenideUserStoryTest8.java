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

import static com.codeborne.selenide.Condition.or;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.logevents.SelenideLogger.addListener;
import static com.codeborne.selenide.logevents.SelenideLogger.removeListener;

/**
 * Teste de aceitacao US8: aceder ao formulario de torneio, em Selenide.
 *
 * @author Afonso Carolo - LEI-99917
 */
@Feature("Battleship - testes de aceitacao")
public class SelenideUserStoryTest8 {
    private static final String BASE_URL = "https://papergames.io/en/battleship";

    /** Abre a pagina e ativa o registo Allure. */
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

    /** Abre a criacao de torneios e confirma o campo Tournament name. */
    @Test
    @Story("US8 - Aceder a criacao de torneios")
    @Description("Selecionar Create tournament e verificar o formulario Tournament creation.")
    public void shouldOpenCreateTournamentForm() {
        $(By.xpath("//*[self::a or self::button][contains(normalize-space(.),'Create tournament')]"))
                .shouldBe(visible).click();
        // Caso a aplicacao solicite identificacao, preenche o nickname.
        $("body").shouldHave(or("formulario ou identificacao",
                text("Tournament creation"), text("Who are you?")));
        SelenideElement nickname = $("input[placeholder='Nickname']");
        if (nickname.isDisplayed()) {
            nickname.setValue("Afonso99917" + (System.currentTimeMillis() % 10000));
            $(By.xpath("//button[contains(normalize-space(.),'Continue')]"))
                    .shouldBe(visible).click();
        }
        $(By.xpath("//h1[contains(normalize-space(.),'Tournament creation')]"))
                .shouldBe(visible);
        $(By.xpath("//*[self::label or self::div or self::span][normalize-space(.)='Tournament name']"))
                .shouldBe(visible);
    }
}
