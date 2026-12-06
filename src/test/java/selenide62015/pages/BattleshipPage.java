package selenide62015.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.ClickOptions.usingJavaScript;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (com Page Factory do Selenide) da página do jogo Batalha Naval em
 * papergames.io. Instancia-se com {@code Selenide.page(BattleshipPage.class)}, que
 * inicializa os campos anotados com {@link FindBy}.
 * Contém apenas localizadores e operações; as asserções ficam na classe de testes.
 */
public class BattleshipPage {

    private static final String URL = "https://papergames.io/en/battleship";

    /** Botões de definições: a página tem uma versão por tamanho de ecrã. */
    @FindBy(css = "app-settings-menu button")
    private ElementsCollection botoesDefinicoes;

    /** Painel de definições apresentado depois de clicar no botão. */
    @FindBy(css = "app-settings-dialog")
    private SelenideElement painelDefinicoes;

    /** Ligação para a página dos planos Plus. */
    @FindBy(linkText = "Remove ads")
    private SelenideElement ligacaoPlanosPlus;

    /** Ligação para os Termos e Condições. */
    @FindBy(linkText = "Terms & conditions")
    private SelenideElement ligacaoTermosECondicoes;

    /** Ligação para a política de privacidade. */
    @FindBy(linkText = "Privacy")
    private SelenideElement ligacaoPoliticaDePrivacidade;

    /** Abre a página do jogo. */
    public void abrir() {
        open(URL);
    }

    /** Clica no botão de definições que estiver visível, por JavaScript. */
    public void clicarBotaoDefinicoes() {
        botoesDefinicoes.filterBy(visible).first().click(usingJavaScript());
    }

    /**
     * Devolve o painel de definições, para o teste verificar a sua visibilidade.
     *
     * @return elemento do painel de definições
     */
    public SelenideElement painelDefinicoes() {
        return painelDefinicoes;
    }

    /** Clica na ligação dos planos Plus, por JavaScript. */
    public void clicarLigacaoPlanosPlus() {
        ligacaoPlanosPlus.scrollIntoView("{block: 'center'}").click(usingJavaScript());
    }

    /** Clica na ligação dos Termos e Condições, por JavaScript. */
    public void clicarLigacaoTermosECondicoes() {
        ligacaoTermosECondicoes.scrollIntoView("{block: 'center'}").click(usingJavaScript());
    }

    /** Clica na ligação da política de privacidade, por JavaScript. */
    public void clicarLigacaoPoliticaDePrivacidade() {
        ligacaoPoliticaDePrivacidade.scrollIntoView("{block: 'center'}").click(usingJavaScript());
    }
}
