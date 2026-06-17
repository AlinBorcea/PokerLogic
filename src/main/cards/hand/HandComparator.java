package main.cards.hand;

public class HandComparator {
    public static int compare(HandInfo hand1, HandInfo hand2) {
        int comparisonResult = hand1.rank().compareTo(hand2.rank());
        return comparisonResult == 0 ? Integer.compare(hand1.highCard().rank(), hand2.highCard().rank()) : comparisonResult;
    }
}
