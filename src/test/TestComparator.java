package test;

import main.cards.components.Card;
import main.cards.hand.HandComparator;
import main.cards.hand.HandInfo;
import main.cards.hand.HandRank;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestComparator {
    @Test
    public void testComparator() {
        var info1 = new HandInfo(HandRank.ONE_PAIR, new Card(7));
        var info2 = new HandInfo(HandRank.HIGH_CARD, new Card(7));

        int result = HandComparator.compare(info1, info2);
        assertTrue(result > 0, "One Pair should beat High Card even if high cards are equal");

        info1 = new HandInfo(HandRank.HIGH_CARD, new Card(14)); // Ace high
        info2 = new HandInfo(HandRank.ONE_PAIR, new Card(2));   // Pair of 2s

        result = HandComparator.compare(info1, info2);
        assertTrue(result < 0, "High Card should lose to One Pair even if High Card has a higher kicker");

        info1 = new HandInfo(HandRank.THREE_OF_A_KIND, new Card(10));
        info2 = new HandInfo(HandRank.THREE_OF_A_KIND, new Card(5));

        result = HandComparator.compare(info1, info2);
        assertTrue(result > 0, "Three of a Kind with a 10 should beat Three of a Kind with a 5");

        info1 = new HandInfo(HandRank.FLUSH, new Card(9));
        info2 = new HandInfo(HandRank.FLUSH, new Card(11));

        result = HandComparator.compare(info1, info2);
        assertTrue(result < 0, "Flush with a 9 should lose to a Flush with an 11");

        info1 = new HandInfo(HandRank.FULL_HOUSE, new Card(12));
        info2 = new HandInfo(HandRank.FULL_HOUSE, new Card(12));

        // Note: It should be impossible to happen since there are only four cards with the same rank in total.
        result = HandComparator.compare(info1, info2);
        assertEquals(0, result, "Identical hand ranks and cards should result in a tie (0)");

        info1 = new HandInfo(HandRank.ROYAL_FLUSH, new Card(14));
        info2 = new HandInfo(HandRank.HIGH_CARD, new Card(2));

        result = HandComparator.compare(info1, info2);
        assertTrue(result > 0, "Royal Flush should strictly beat High Card");
    }
}
