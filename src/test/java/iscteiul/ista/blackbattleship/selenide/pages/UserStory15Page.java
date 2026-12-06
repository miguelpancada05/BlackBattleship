package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide) da user story US15 — Consultar tabela de classificação diária (Daily leaderboard).
 *
 * @author 129787
 */
public class UserStory15Page extends BattleshipSelenidePage {

    /** Link "See all" da Daily leaderboard na página principal. */
    @FindBy(linkText = "See all")
    private SelenideElement seeAllLeaderboardLink;

    /** Cabeçalho da tabela de classificação apresentada. */
    @FindBy(css = ".tvh__name")
    private SelenideElement leaderboardHeader;

    /**
     * Clica em "See all" para abrir a tabela de classificação diária completa.
     */
    public void clickSeeAllLeaderboard() {
        seeAllLeaderboardLink.shouldBe(visible, Duration.ofSeconds(15))
                .scrollIntoView("{block: 'center'}")
                .click();
        pause();
    }

    /**
     * @return {@code true} se a tabela de classificação estiver visível
     */
    public boolean isLeaderboardDisplayed() {
        return leaderboardHeader.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed();
    }
}