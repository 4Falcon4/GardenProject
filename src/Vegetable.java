public class Vegetable extends Plant {
    private VegetableType type;

    public Vegetable(VegetableType type, int row, int col) {
        super(row, col);
        this.type = type;
    }

    @Override
    public char getIcon() {
        return type.toString().toLowerCase().charAt(0);
    }

    public enum VegetableType {
        GARLIC,
        ZUCCHINI,
        TOMATO,
        YAM,
        LETTUCE;
    }
}
