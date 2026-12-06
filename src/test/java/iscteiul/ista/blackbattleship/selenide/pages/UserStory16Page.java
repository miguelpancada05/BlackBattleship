package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide) da user story US16 — Alterar o idioma da interface para Português.
 *
 * @author 129787
 */
public class UserStory16Page extends BattleshipSelenidePage {

    /** Botões do menu de definições na barra superior (desktop e mobile). */
    @FindBy(css = "app-settings-menu button")
    private ElementsCollection settingsMenuButtons;

    /** Seletor de idioma dentro da janela de definições. */
    @FindBy(xpath = "//mat-dialog-container//button[contains(.,'English')] | //mat-dialog-container//label[contains(.,'Language')]")
    private SelenideElement languageDropdownTrigger;

    /** Opção "Português" no menu de idiomas. */
    @FindBy(xpath = "//button[contains(.,'Português')] | //*[contains(@class,'mat-mdc-menu-item') and contains(.,'Português')]")
    private SelenideElement portugueseOption;

    /** Texto do botão principal de jogo contra o robô após alteração de idioma. */
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotButtonText;

    /**
     * Abre o menu de definições clicando no botão visível da barra superior.
     */
    public void openSettingsMenu() {
        for (SelenideElement btn : settingsMenuButtons) {
            if (btn.isDisplayed() && btn.isEnabled()) {
                btn.click();
                settingsDialog.shouldBe(visible, Duration.ofSeconds(10));
                pause();
                return;
            }
        }
        throw new IllegalStateException("Nenhum botão visível do menu de definições foi encontrado.");
    }

    /**
     * Abre o menu pendente de seleção de idioma.
     */
    public void openLanguageDropdown() {
        languageDropdownTrigger.shouldBe(visible, Duration.ofSeconds(15)).click();
        pause();
    }

    /**
     * Seleciona o idioma Português na lista.
     */
    public void selectPortugueseLanguage() {
        portugueseOption.shouldBe(visible, Duration.ofSeconds(15)).click();
        pause();
    }

    /**
     * @return texto atual visível no botão principal de jogo contra o robô
     */
    public String getPlayVsRobotButtonText() {
        return playVsRobotButtonText.shouldBe(visible, Duration.ofSeconds(15)).getText().trim();
    }
}