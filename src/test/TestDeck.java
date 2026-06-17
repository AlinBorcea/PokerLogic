package test;

import main.cards.components.Card;
import main.cards.components.Deck;
import org.junit.jupiter.api.Test;

public class TestDeck {
    @Test
    public void testTakeOne() {
        var deck = new Deck();
        for (int i = 0; i < Card.TOTAL_CARDS; i++) {
            var card = deck.takeOne();
            assert card.isPresent();
        }
        var card = deck.takeOne();
        assert card.isEmpty();
    }
}
