package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object (Selenide) da user story US11 — Visualizar o estado de um navio afundado.
 * <p>
 * Um acerto num navio ainda à tona fica marcado com {@code .hit.fire}; quando todas as
 * células de um navio são atingidas, passam a mostrar uma caveira ({@code .hit.is-destroyed}).
 *
 * @author 122652
 */
public class UserStory11Page extends BattleshipSelenidePage {

    /** @return células de navios do adversário já afundados (caveira) */
    public ElementsCollection destroyedCells() {
        return $$(".opponent app-battleship-board .hit.is-destroyed");
    }

    /** @return células com acertos (afundados ou não) */
    public ElementsCollection hitCells() {
        return $$(".opponent app-battleship-board .hit");
    }

    /** @return células com um acerto (fogo) num navio que ainda não foi afundado */
    private ElementsCollection openHitCells() {
        return $$(".opponent app-battleship-board td:has(.hit.fire)");
    }

    /** @return {@code true} se pelo menos um navio do adversário estiver afundado */
    public boolean isAnyShipSunk() {
        return !destroyedCells().isEmpty();
    }

    /**
     * Dispara até afundar um navio, terminar a partida ou atingir o número máximo de tiros,
     * com a estratégia "caça e alvo": dispara em xadrez até acertar num navio e, a partir daí,
     * dispara nas células vizinhas dos acertos até o navio ir ao fundo.
     *
     * @param maxShots número máximo de tiros a disparar
     * @return {@code true} se tiver afundado pelo menos um navio
     */
    public boolean fireUntilShipSunk(int maxShots) {
        List<int[]> huntOrder = checkerboardOrder();
        int shots = 0;
        while (!isAnyShipSunk() && !isGameOver() && shots < maxShots) {
            int[] cell = nextTarget();
            if (cell == null) {
                cell = huntOrder.stream().filter(c -> !isCellShot(c[0], c[1])).findFirst().orElse(null);
            }
            if (cell == null) {
                break;
            }
            fireAt(cell[0], cell[1]);
            shots++;
        }
        return isAnyShipSunk();
    }

    /** @return célula vizinha (ainda por disparar) de um acerto num navio não afundado, ou {@code null} */
    private int[] nextTarget() {
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        for (SelenideElement hitCell : openHitCells()) {
            // a classe da célula é do tipo "cell-R-C"
            String[] parts = hitCell.getAttribute("class").split("\\s+")[0].split("-");
            int r = Integer.parseInt(parts[1]);
            int c = Integer.parseInt(parts[2]);
            for (int[] d : directions) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < 10 && nc >= 0 && nc < 10 && !isCellShot(nr, nc)) {
                    return new int[]{nr, nc};
                }
            }
        }
        return null;
    }

    /** Ordem dos tiros: padrão em xadrez (encontra qualquer navio com tamanho >= 2) e depois o resto. */
    private List<int[]> checkerboardOrder() {
        List<int[]> order = new ArrayList<>();
        for (int parity = 0; parity <= 1; parity++) {
            for (int r = 0; r < 10; r++) {
                for (int c = 0; c < 10; c++) {
                    if ((r + c) % 2 == parity) {
                        order.add(new int[]{r, c});
                    }
                }
            }
        }
        return order;
    }
}
