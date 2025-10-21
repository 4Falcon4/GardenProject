public class Flower extends Plant {
    private FlowerType type;

    public Flower(FlowerType type, int row, int col) {
        super(row, col);
        this.type = type;
    }

    @Override
    public char getIcon() {
        return type.toString().toLowerCase().charAt(0);
    }

    public enum FlowerType {
        IRIS,
        LILY,
        Rose,
        Daisy,
        Tulip,
        Sunflower;
    }
}
