package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object Class da user story US11 — Visualizar estado de navio afundado.
 * <p>
 * Representa o tabuleiro do adversário durante a partida. Um acerto fica marcado com
 * {@code .hit.fire} e, quando todas as células de um navio são atingidas, essas células passam
 * a mostrar uma caveira com as classes {@code .hit.is-destroyed}.
 *
 * @author 122652
 */
public class UserStory11 extends BattleshipPage {

    /** Células de navios do adversário já afundados. */
    private static final By DESTROYED_CELLS = By.cssSelector(".opponent app-battleship-board .hit.is-destroyed");
    /** Células do adversário com um acerto (fogo) num navio que ainda não foi afundado. */
    private static final By OPEN_HIT_CELLS = By.cssSelector(".opponent app-battleship-board td:has(.hit.fire)");
    /** Células com acertos (afundados ou não). */
    private static final By HIT_CELLS = By.cssSelector(".opponent app-battleship-board .hit");

    /**
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory11(WebDriver driver) {
        super(driver);
    }

    /** @return número de células com acerto no tabuleiro do adversário */
    public int countHitCells() {
        return driver.findElements(HIT_CELLS).size();
    }

    /** @return número de células de navios afundados no tabuleiro do adversário */
    public int countDestroyedCells() {
        return driver.findElements(DESTROYED_CELLS).size();
    }

    /** @return {@code true} se pelo menos um navio do adversário estiver afundado */
    public boolean isAnyShipSunk() {
        return countDestroyedCells() > 0;
    }

    /**
     * Dispara até afundar um navio, terminar a partida ou atingir o número máximo de tiros.
     * Usa a estratégia "caça e alvo": dispara em xadrez até acertar num navio e, a partir daí,
     * dispara nas células vizinhas dos acertos até o navio ir ao fundo.
     *
     * @param maxShots número máximo de tiros a disparar
     * @return {@code true} se tiver afundado pelo menos um navio
     */
    public boolean fireUntilShipSunk(int maxShots) {
        List<int[]> huntOrder = shootingOrder();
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
        for (WebElement hitCell : driver.findElements(OPEN_HIT_CELLS)) {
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
    private List<int[]> shootingOrder() {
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
