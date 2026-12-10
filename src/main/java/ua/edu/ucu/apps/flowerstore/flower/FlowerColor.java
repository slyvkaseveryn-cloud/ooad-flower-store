package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours. Each constant keeps its hex code, and toString() returns it.
 * An enum lets only valid colours through, unlike a setter that takes any String.
 */
public enum FlowerColor {
    RED("#FF0000"), BLUE("#0000FF"), WHITE("#FFFFFF"), YELLOW("#FFFF00");

    private final String hexCode;

    FlowerColor(String hexCode) {
        this.hexCode = hexCode;
    }

    @Override
    public String toString() {
        return hexCode;
    }
}
