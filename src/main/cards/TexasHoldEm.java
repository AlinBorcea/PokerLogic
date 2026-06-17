package main.cards;

import main.cards.systems.BaseGame;

import java.util.List;
import java.util.Scanner;

public class TexasHoldEm {
    final BaseGame gameSystem = new BaseGame(new GameConfig(2, 0, 2, 100), List.of("P1", "P2"));

    public TexasHoldEm() throws Exception {
    }

    public void start(Scanner scanner) throws Exception {
        System.out.println("Texas Hold'em game started");

        do {
            gameSystem.gotoInitialState();
            playGame(scanner);
        } while (gameSystem.noPlayerIsOutOfChips());

        System.out.println("Texas Hold'em game ended");
    }

    private void playGame(Scanner scanner) throws Exception {
        System.out.println("Ante betting round");
        bettingRound(scanner);

        System.out.println("Deal hands and betting round");
        gameSystem.dealHandsToPlayers();
        bettingRound(scanner);

        System.out.println("The Flop");
        gameSystem.addCardsFromDeckOnTable(3);
        bettingRound(scanner);

        System.out.println("The Turn");
        gameSystem.addCardsFromDeckOnTable(1);
        bettingRound(scanner);

        System.out.println("The River");
        gameSystem.addCardsFromDeckOnTable(1);
        bettingRound(scanner);

        System.out.println("Finale");
        gameSystem.combinePlayerCardsAndTableCards();
        System.out.println(gameSystem.getWinner());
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
