package main;

import main.cards.BasicGame;
import main.cards.FiveCardDraw;
import main.cards.TexasHoldEm;
import main.cards.components.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        var game = new TexasHoldEm();
        game.start(new Scanner(System.in));
    }
}