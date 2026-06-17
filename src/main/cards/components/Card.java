package main.cards.components;

public record Card(int id) {
    public static final int RANK_COUNT = 13;
    public static final int SUIT_COUNT = 4;
    public static final int TOTAL_CARDS = RANK_COUNT * SUIT_COUNT; // 52

    private static final String[] rankNames = new String[]{"Ace", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};
    private static final String[] suitNames = new String[]{"Hearts", "Diamonds", "Clubs", "Spades"};
    private static final String[] suitIcons = new String[]{"\u2665", "\u2666", "\u2663", "\u2660"};

    public Card {
        if (id < 0 || id >= TOTAL_CARDS)
            throw new IllegalArgumentException("Card ID must be between 0 and " + (TOTAL_CARDS - 1) + ". Given: " + id);
    }

    public int rank() {
        return id % RANK_COUNT;
    }

    public int suit() {
        return id / RANK_COUNT;
    }

    public String rankName() {
        return rankNames[rank()];
    }

    public String suitName() {
        return suitNames[suit()];
    }

    public String name() {
        return rankName() + " of " + suitName() + " " + suitIcons[suit()];
    }
}
