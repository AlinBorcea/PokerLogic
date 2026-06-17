package main.cards;

import main.cards.systems.BaseGame;

import java.util.List;
import java.util.Scanner;

public class FiveCardDraw {
    final BaseGame gameSystem = new BaseGame(new GameConfig(5, 0, 2, 100), List.of("P1", "P2"));

    public FiveCardDraw() throws Exception {

    }

    public void start(Scanner scanner) throws Exception {
        System.out.println("FiveCardDraw game started");

        do {
            gameSystem.gotoInitialState();
            playGame(scanner);
        } while (gameSystem.noPlayerIsOutOfChips());


        System.out.println("FiveCardDraw game ended");
    }

    private void playGame(Scanner scanner) throws Exception {
        System.out.println("Ante betting round");
        bettingRound(scanner);

        System.out.println("Deal hands and betting round");
        gameSystem.dealHandsToPlayers();
        bettingRound(scanner);

        System.out.println("Finale");
        System.out.println(gameSystem.getWinner().name);
    }

    private void bettingRound(Scanner scanner) {
        System.out.println("Players are betting");

        System.out.println("Bet $25? 1 = yes, 2 = no");
        var x = scanner.nextInt();
        if (x == 1) {
            gameSystem.placeBetOnCurrentPlayer(25);
        }

        gameSystem.gotoNextPlayer();
        gameSystem.placeBetOnCurrentPlayer(25);
        gameSystem.gotoNextPlayer();
    }
}
