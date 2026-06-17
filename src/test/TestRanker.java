package test;

import main.cards.components.Card;
import main.cards.hand.HandRank;
import main.cards.hand.HandRanker;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestRanker {
    @Test
    void rank() throws Exception {
        // ROYAL_FLUSH
        // Hearts: 10, J, Q, K, A | Spades: 10, J, Q, K, A
        var royalFlush1 = new ArrayList<>(List.of(new Card(9), new Card(10), new Card(11), new Card(12), new Card(0)));
        var royalFlush2 = new ArrayList<>(List.of(new Card(48), new Card(49), new Card(50), new Card(51), new Card(39)));
        assert HandRanker.rank(royalFlush1).rank() == HandRank.ROYAL_FLUSH;
        assert HandRanker.rank(royalFlush2).rank() == HandRank.ROYAL_FLUSH;

        // STRAIGHT_FLUSH
        // Hearts: 5, 6, 7, 8, 9 | Diamonds: A, 2, 3, 4, 5 (Ace-low)
        var straightFlush1 = new ArrayList<>(List.of(new Card(4), new Card(5), new Card(6), new Card(7), new Card(8)));
        var straightFlush2 = new ArrayList<>(List.of(new Card(13), new Card(14), new Card(15), new Card(16), new Card(17)));
        assert HandRanker.rank(straightFlush1).rank() == HandRank.STRAIGHT_FLUSH;
        assert HandRanker.rank(straightFlush2).rank() == HandRank.STRAIGHT_FLUSH;

        // FOUR_OF_A_KIND
        // Four Aces + King of Spades | Four Tens + Two of Hearts
        var fourOfAKind1 = new ArrayList<>(List.of(new Card(0), new Card(13), new Card(26), new Card(39), new Card(51)));
        var fourOfAKind2 = new ArrayList<>(List.of(new Card(9), new Card(22), new Card(35), new Card(48), new Card(1)));
        assert HandRanker.rank(fourOfAKind1).rank() == HandRank.FOUR_OF_A_KIND;
        assert HandRanker.rank(fourOfAKind2).rank() == HandRank.FOUR_OF_A_KIND;

        // FULL_HOUSE
        // Three Kings + Two Queens | Three Jacks + Two Aces
        var fullHouse1 = new ArrayList<>(List.of(new Card(12), new Card(25), new Card(38), new Card(11), new Card(24)));
        var fullHouse2 = new ArrayList<>(List.of(new Card(10), new Card(23), new Card(36), new Card(0), new Card(13)));
        assert HandRanker.rank(fullHouse1).rank() == HandRank.FULL_HOUSE;
        assert HandRanker.rank(fullHouse2).rank() == HandRank.FULL_HOUSE;

        // FLUSH
        // Diamonds (non-sequential) | Clubs (non-sequential)
        var flush1 = new ArrayList<>(List.of(new Card(13), new Card(15), new Card(18), new Card(21), new Card(24)));
        var flush2 = new ArrayList<>(List.of(new Card(26), new Card(27), new Card(30), new Card(35), new Card(38)));
        assert HandRanker.rank(flush1).rank() == HandRank.FLUSH;
        assert HandRanker.rank(flush2).rank() == HandRank.FLUSH;

        // STRAIGHT
        // Mixed suits: 4, 5, 6, 7, 8 | Mixed suits: A, 2, 3, 4, 5 (Ace-low)
        var straight1 = new ArrayList<>(List.of(new Card(3), new Card(17), new Card(31), new Card(45), new Card(7)));
        var straight2 = new ArrayList<>(List.of(new Card(0), new Card(14), new Card(28), new Card(42), new Card(4)));
        assert HandRanker.rank(straight1).rank() == HandRank.STRAIGHT;
        assert HandRanker.rank(straight2).rank() == HandRank.STRAIGHT;

        // THREE_OF_A_KIND
        // Three Nines + Jack + Deuce | Three Aces + Seven + Eight
        var threeOfAKind1 = new ArrayList<>(List.of(new Card(8), new Card(21), new Card(34), new Card(10), new Card(1)));
        var threeOfAKind2 = new ArrayList<>(List.of(new Card(0), new Card(13), new Card(26), new Card(6), new Card(7)));
        assert HandRanker.rank(threeOfAKind1).rank() == HandRank.THREE_OF_A_KIND;
        assert HandRanker.rank(threeOfAKind2).rank() == HandRank.THREE_OF_A_KIND;

        // TWO_PAIR
        // Pairs of Aces + Pair of Kings + Jack | Pair of Tens + Pair of Fives + Four
        var twoPair1 = new ArrayList<>(List.of(new Card(0), new Card(13), new Card(12), new Card(25), new Card(10)));
        var twoPair2 = new ArrayList<>(List.of(new Card(9), new Card(22), new Card(4), new Card(17), new Card(3)));
        assert HandRanker.rank(twoPair1).rank() == HandRank.TWO_PAIR;
        assert HandRanker.rank(twoPair2).rank() == HandRank.TWO_PAIR;

        // ONE_PAIR
        // Pairs of Aces + 3, 4, 5 kicker | Pair of Jacks + 7, 8, 9 kicker
        var onePair1 = new ArrayList<>(List.of(new Card(0), new Card(13), new Card(2), new Card(3), new Card(4)));
        var onePair2 = new ArrayList<>(List.of(new Card(10), new Card(23), new Card(6), new Card(7), new Card(8)));
        assert HandRanker.rank(onePair1).rank() == HandRank.ONE_PAIR;
        assert HandRanker.rank(onePair2).rank() == HandRank.ONE_PAIR;

        // HIGH_CARD
        // Mixed suits, no connections, Ace high | Mixed suits, King high
        var highCard1 = new ArrayList<>(List.of(new Card(0), new Card(15), new Card(29), new Card(43), new Card(6)));
        var highCard2 = new ArrayList<>(List.of(new Card(12), new Card(2), new Card(16), new Card(49), new Card(4)));
        assert HandRanker.rank(highCard1).rank() == HandRank.HIGH_CARD;
        assert HandRanker.rank(highCard2).rank() == HandRank.HIGH_CARD;
    }

    @Test
    void rawDifferenceArray() {
        var cards = List.of(new Card(1), new Card(6), new Card(32), new Card(37), new Card(38));
        assert Arrays.equals(HandRanker.rawDifferenceArray(cards), new int[]{5, 26, 5, 1});
    }

    @Test
    void differenceArrayIgnoringSuite() {
        var cards = List.of(new Card(1), new Card(6), new Card(32), new Card(37), new Card(40));
        assert Arrays.equals(HandRanker.differenceArrayIgnoringSuite(cards), new int[]{0, 5, 0, 5});
    }

    @Test
    void suiteOfEachCard() {
        var cards0 = List.of(new Card(1), new Card(6), new Card(7), new Card(8), new Card(12));
        var cards1 = List.of(new Card(15), new Card(16), new Card(20), new Card(22), new Card(25));
        var cards2 = List.of(new Card(27), new Card(30), new Card(32), new Card(37), new Card(38));
        var cards3 = List.of(new Card(40), new Card(43), new Card(44), new Card(50), new Card(51));

        assert Arrays.equals(HandRanker.suiteOfEachCard(cards0), new int[]{0, 0, 0, 0, 0});
        assert Arrays.equals(HandRanker.suiteOfEachCard(cards1), new int[]{1, 1, 1, 1, 1});
        assert Arrays.equals(HandRanker.suiteOfEachCard(cards2), new int[]{2, 2, 2, 2, 2});
        assert Arrays.equals(HandRanker.suiteOfEachCard(cards3), new int[]{3, 3, 3, 3, 3});
    }

    @Test
    void frequencyNoSuite() {
        var cards = new ArrayList<Card>(52);
        for (int i = 0; i < 52; i++) {
            var card = new Card(i);
            cards.add(card);
        }

        assert Arrays.equals(HandRanker.frequencyNoSuite(cards), new int[]{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4});
    }
}
