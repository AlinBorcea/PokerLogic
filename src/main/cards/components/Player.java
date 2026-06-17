package main.cards.components;

import java.util.ArrayList;
import java.util.List;

public class Player {
    public final String name;
    public final List<Card> hand = new ArrayList<>();
    public int chips;

    public Player(String name, int chips) {
        this.name = name;
        this.chips = chips;
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                '}';
    }
}
