package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object da página principal da JetBrains (https://www.jetbrains.com/).
 * Localizadores atualizados para o novo layout do site.
 */
public class MainPage {

    /** Botão do menu "Products" no cabeçalho. */
    @FindBy(css = "button[aria-label='Products: Open submenu']")
    public WebElement productsMenuButton;

    /** Link de sugestão ("Find your tool") dentro do submenu Products. */
    @FindBy(xpath = "//div[@data-test='main-submenu']//a[@data-test='suggestion-link']")
    public WebElement findYourToolsButton;

    /** Submenu que abre ao clicar em Products. */
    @FindBy(css = "div[data-test='main-submenu']")
    public WebElement submenu;

    /** Lupa de pesquisa no cabeçalho. */
    @FindBy(css = "[data-test='site-header-search-action']")
    public WebElement searchButton;

    /** Caixa de texto da pesquisa (aparece depois de clicar na lupa). */
    @FindBy(css = "input[data-test-id='search-input']")
    public WebElement searchField;

    /** Botão "Accept All" do aviso de cookies. */
    @FindBy(css = "button.ch2-allow-all-btn")
    public WebElement cookieAllowButton;

    public MainPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    /** Fecha o aviso de cookies, se aparecer. */
    public void closePopUp() {
        try {
            cookieAllowButton.click();
        } catch (Exception e) {
            // aviso de cookies não apareceu — segue em frente
        }
    }
}
