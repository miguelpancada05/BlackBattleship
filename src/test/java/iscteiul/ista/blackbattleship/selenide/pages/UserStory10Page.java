package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.ElementsCollection;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object (Selenide) da user story US10 — Efetuar disparos no tabuleiro do adversário.
 * <p>
 * Um tiro na água fica marcado com {@code .no-hit} e um acerto num navio com {@code .hit}.
 *
 * @author 122652
 */
public class UserStory10Page extends BattleshipSelenidePage {

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return {@code true} se o tiro nessa célula tiver caído na água
     */
    public boolean isMiss(int row, int column) {
        return $(cellCss(row, column) + " .no-hit").exists();
    }

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return {@code true} se o tiro nessa célula tiver acertado num navio
     */
    public boolean isHit(int row, int column) {
        return $(cellCss(row, column) + " .hit").exists();
    }

    /** @return células do tabuleiro do adversário que já receberam um tiro */
    public ElementsCollection shotCells() {
        return $$(".opponent app-battleship-board td .no-hit, .opponent app-battleship-board td .hit");
    }
}
