public class Tree extends Plant {
    private TreeType type;

    public Tree(TreeType type, int row, int col) {
        super(row, col);
        this.type = type;
    }

    @Override
    public char getIcon() {
        return type.toString().toLowerCase().charAt(0);
    }

    public enum TreeType {
        OAK,
        WILLOW,
        BANANA,
        COCONUT,
        PINE;
    }
    
    public static void cut() {
        var garden = Garden.gardenGrid;
        for (int i = Garden.rows - 1; i <= Garden.rows + 1; i++) {
            for (int j = Garden.columns - 1; j <= Garden.columns + 1; j++) {
                if (garden[i][j] instanceof Tree)
                    Garden.gardenGrid[i][j] = null;
            }
        }
    }
}
