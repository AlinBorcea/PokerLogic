package main.cards.systems;

import main.cards.GameConfig;
import main.cards.components.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class PlayerWheel {
    private final List<Player> players;
    private int currentPlayerIndex = 0;

    public PlayerWheel(List<String> names, GameConfig config) {
        this.players = new ArrayList<>(config.numberOfPlayers());
        names.forEach(name -> players.add(new Player(name, config.startingChips())));
    }

    public void gotoInitialState() {
        players.forEach(player -> player.hand.clear());
        currentPlayerIndex = 0;
    }

    public Stream<Player> getStream() {
        return players.stream();
    }

    public Player getCurrent() {
        return players.get(currentPlayerIndex);
    }

    public int getSize() {
        return players.size();
    }

    public void gotoNextPlayer() {
        if (currentPlayerIndex == players.size()-1) {
            currentPlayerIndex = 0;
            return;
        }
        currentPlayerIndex++;
    }
}
