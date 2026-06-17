package test;

import main.cards.components.Card;
import org.junit.jupiter.api.Test;

public class TestCard {
    @Test
    public void testCardName() {
        for (int i = 0; i < Card.TOTAL_CARDS; i++) {
            var card = new Card(i);
            System.out.println(card.name());
        }
    }
}
