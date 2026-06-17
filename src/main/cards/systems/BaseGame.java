package main.cards.systems;

import main.cards.GameConfig;
import main.cards.components.Player;

import java.util.List;

public class BaseGame {
    private final GameConfig config;
    private final GameData gameData;

    public BaseGame(GameConfig gameConfig, List<String> playersNames) throws Exception {
        if (playersNames.size() != gameConfig.numberOfPlayers())
            throw new Exception("Number of player names differs number of players");

        this.config = gameConfig;
        gameData = new GameData(playersNames, config);
    }

    public void gotoInitialState() throws Exception {
        gameData.gotoInitialState();
    }

    public void dealHandsToPlayers() {
        gameData.dealHandsToPlayers(config.cardPerPlayer());
    }

    public void placeBetOnCurrentPlayer(int amount) {
        gameData.placeBetOnCurrentPlayer(amount);
    }

    public void addCardsFromDeckOnTable(int howMany) {
        gameData.addCardsOnTableFromDeck(howMany);
    }

    public void gotoNextPlayer() {
        gameData.gotoNextPlayer();
    }

    public Player getWinner() throws Exception {
        return gameData.getWinner();
    }

    public boolean noPlayerIsOutOfChips() {
        return gameData.noPlayerIsOutOfChips();
    }

    public void combinePlayerCardsAndTableCards() {
        gameData.combinePlayerCardsAndTableCards();
    }
}
