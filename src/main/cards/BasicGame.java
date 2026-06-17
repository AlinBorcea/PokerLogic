package main.cards;

import main.cards.systems.BaseGame;

import java.util.List;
import java.util.Scanner;

public class BasicGame {
    final BaseGame gameSystem = new BaseGame(new GameConfig(5, 0, 2, 100), List.of("P1", "P2"));

    public BasicGame() throws Exception {
        gameSystem.gotoInitialState();
    }

    public void start(Scanner scanner) throws Exception {
        System.out.println("BasicGame started");

        System.out.println("Bet? 1 = yes, 2 = no");
        int x = scanner.nextInt();
        gameSystem.dealHandsToPlayers();

        if (x == 1) {
            System.out.println("Winner is " + gameSystem.getWinner());
        }

        System.out.println("BasicGame ended");
    }
}
