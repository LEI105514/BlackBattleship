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
 * Teste de aceitacao US7: obter um convite para jogar com um amigo, em Selenide.
 *
 * @author Afonso Carolo - LEI-99917
 */
@Feature("Battleship - testes de aceitacao")
public class SelenideUserStoryTest7 {
    private static final String BASE_URL = "https://papergames.io/en/battleship";

    /** Abre o Battleship e ativa o registo Allure. */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1353x900";
        Configuration.timeout = 15000;
        addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
        open(BASE_URL);
    }

    /** Fecha o Chrome e remove o listener Allure. */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
        removeListener("allure");
    }

    /** Gera um convite e confirma a mensagem de partilha. */
    @Test
    @Story("US7 - Convidar um amigo")
    @Description("Escolher Play with a friend, indicar nickname se necessario e confirmar o convite.")
    public void shouldCreateFriendInvitation() {
        $(By.xpath("//button[contains(normalize-space(.),'Play with a friend')]"))
                .shouldBe(visible).click();
        // O site pode reconhecer uma sessao anterior e dispensar o nickname.
        $("body").shouldHave(or("pedido de nickname ou convite",
                text("Who are you?"), text("Share this link with a friend")));
        SelenideElement nickname = $("input[placeholder='Nickname']");
        if (nickname.isDisplayed()) {
            nickname.setValue("Afonso99917" + (System.currentTimeMillis() % 10000));
            $(By.xpath("//button[contains(normalize-space(.),'Continue')]"))
                    .shouldBe(visible).click();
        }
        $(By.xpath("//*[contains(text(),'Share this link with a friend')]"))
                .shouldBe(visible);
    }
}
