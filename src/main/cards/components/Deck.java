package main.cards.components;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Deck {
    private final List<Card> cards = new ArrayList<>(Card.TOTAL_CARDS);

    public Deck() {
        for (int i = 0; i < Card.TOTAL_CARDS; i++) {
            cards.add(new Card(i));
        }
        Collections.shuffle(cards);
    }

    public Optional<Card> takeOne() {
        if (cards.isEmpty()) return Optional.empty();
        return Optional.of(cards.removeLast());
    }
}
