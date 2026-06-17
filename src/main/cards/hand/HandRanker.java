package main.cards.hand;

import main.cards.components.Card;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class HandRanker {
    public static HandInfo rank(List<Card> cards) throws Exception {
        if (cards.size() < 5) throw new Exception("Minimum size of a hand is 5");

        cards.sort(Comparator.comparingInt(Card::id));

        // Raw Difference
        var rawDifferenceArray = rawDifferenceArray(cards);

        // Difference
        var differenceArrayIgnoringSuite = differenceArrayIgnoringSuite(cards);

        // Suite of each card
        var suiteOfEachCard = suiteOfEachCard(cards);

        // Frequency
        var frequencyNoSuite = frequencyNoSuite(cards);

        if (Arrays.equals(rawDifferenceArray, new int[]{9, 1, 1, 1}))
            return new HandInfo(HandRank.ROYAL_FLUSH, cards.getLast());

        else if (Arrays.equals(rawDifferenceArray, new int[]{1, 1, 1, 1}))
            return new HandInfo(HandRank.STRAIGHT_FLUSH, cards.getLast());

        else if (intArrayContains(frequencyNoSuite, 4))
            return new HandInfo(HandRank.FOUR_OF_A_KIND, new Card(indexOfValueFromEndToBeginning(frequencyNoSuite, 4)));

        else if (intArrayContains(frequencyNoSuite, 3) && intArrayContains(frequencyNoSuite, 2))
            return new HandInfo(HandRank.FULL_HOUSE, new Card(indexOfValueFromEndToBeginning(frequencyNoSuite, 3)));

        else if (intArrayAllElementsAreEqual(suiteOfEachCard)) return new HandInfo(HandRank.FLUSH, cards.getLast());

        else if (Arrays.equals(differenceArrayIgnoringSuite, new int[]{1, 1, 1, 1}))
            return new HandInfo(HandRank.STRAIGHT, cards.getLast());

        else if (intArrayContains(frequencyNoSuite, 3))
            return new HandInfo(HandRank.THREE_OF_A_KIND, new Card(indexOfValueFromEndToBeginning(frequencyNoSuite, 3)));

        else if (intArrayContainsDuplicate(frequencyNoSuite, 2))
            return new HandInfo(HandRank.TWO_PAIR, new Card(indexOfValueFromEndToBeginning(frequencyNoSuite, 2)));

        else if (intArrayContains(frequencyNoSuite, 2))
            return new HandInfo(HandRank.ONE_PAIR, new Card(indexOfValueFromEndToBeginning(frequencyNoSuite, 2)));

        return new HandInfo(HandRank.HIGH_CARD, cards.getLast());
    }

    public static int[] rawDifferenceArray(List<Card> cards) {
        var differenceArray = new int[cards.size() - 1];

        for (int i = cards.size() - 1; i > 0; i--) {
            differenceArray[i - 1] = cards.get(i).id() - cards.get(i - 1).id();
        }

        return differenceArray;
    }

    public static int[] differenceArrayIgnoringSuite(List<Card> cards) {
        var differenceArray = new int[cards.size() - 1];
        var cardsCopy = new ArrayList<Card>(cards.size());
        cards.forEach(card -> cardsCopy.add(new Card(card.rank())));
        cardsCopy.sort(Comparator.comparingInt(Card::id));

        for (int i = cardsCopy.size() - 1; i > 0; i--) {
            differenceArray[i - 1] = cardsCopy.get(i).id() - cardsCopy.get(i - 1).id();
        }

        return differenceArray;
    }

    public static int[] suiteOfEachCard(List<Card> cards) {
        var suiteOfEachCard = new int[cards.size()];
        for (int i = 0; i < cards.size(); i++) {
            suiteOfEachCard[i] = cards.get(i).id() / Card.RANK_COUNT;
        }

        return suiteOfEachCard;
    }

    public static int[] frequencyNoSuite(List<Card> cards) {
        var freq = new int[13];
        cards.forEach(card -> freq[card.id() % Card.RANK_COUNT]++);
        return freq;
    }

    // Utils
    public static boolean intArrayContains(int[] array, int value) {
        for (int x : array) {
            if (x == value) return true;
        }
        return false;
    }

    public static boolean intArrayAllElementsAreEqual(int[] array) {
        int y = array[0];
        for (int x : array) {
            if (x != y) return false;
        }
        return true;
    }

    public static boolean intArrayContainsDuplicate(int[] array, int value) {
        int counter = 0;
        for (int x : array) {
            if (x == value) counter++;
        }
        return counter >= 2;
    }

    public static int indexOfValueFromEndToBeginning(int[] array, int value) {
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] == value) return i;
        }
        return -1;
    }
}
