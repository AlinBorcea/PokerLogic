package main.cards.systems;

import main.cards.GameConfig;
import main.cards.components.Deck;
import main.cards.components.Player;
import main.cards.components.Table;
import main.cards.hand.HandComparator;
import main.cards.hand.HandRanker;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class GameData {
    private final PlayerWheel playerWheel;
    private Table table;
    private Deck deck;

    public GameData(List<String> names, GameConfig config) {
        playerWheel = new PlayerWheel(names, config);
        gotoInitialState();
    }

    public void gotoInitialState() {
        playerWheel.gotoInitialState();
        table = new Table();
        deck = new Deck();
    }

    public void dealHandsToPlayers(int cardsPerPlayer) {
        playerWheel.getStream().forEach(player -> {
            for (int i = 0; i < cardsPerPlayer; i++) {
                var card = deck.takeOne().get();
                player.hand.add(card);
            }
        });
    }

    public void placeBetOnCurrentPlayer(int amount) {
        if (amount <= 0) return;

        var player = playerWheel.getCurrent();
        var bet = (player.chips - amount) < 0 ? player.chips : amount;

        player.chips -= bet;
        table.chips += bet;
    }

    public void addCardsOnTableFromDeck(int howMany) {
        for (int i = 0; i < howMany; i++) {
            table.cards.add(deck.takeOne().get());
        }
    }

    public void gotoNextPlayer() {
        playerWheel.gotoNextPlayer();
    }

    public Player getWinner() throws Exception {
        var winnerPlayer = playerWheel.getCurrent();
        var winnerHand = HandRanker.rank(winnerPlayer.hand);

        for (int i = 1; i < playerWheel.getSize(); i++) {
            playerWheel.gotoNextPlayer();
            var current = playerWheel.getCurrent();
            var currentHand = HandRanker.rank(current.hand);

            if (HandComparator.compare(winnerHand, currentHand) < 0) {
                winnerPlayer = current;
                winnerHand = currentHand;
            }
        }

        winnerPlayer.chips += table.chips;
        table.chips = 0;

       return winnerPlayer;
    }

    public boolean noPlayerIsOutOfChips() {
        AtomicBoolean statement = new AtomicBoolean(true);
        playerWheel.getStream().forEach(player -> {
            if (player.chips == 0) statement.set(false);
        });

        return statement.get();
    }

    public void combinePlayerCardsAndTableCards() {
        playerWheel.getStream().forEach(player -> {
            player.hand.addAll(table.cards);
        });
    }
}
