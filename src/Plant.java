public abstract class Plant {
    protected int growth;
    protected int row;
    protected int col;
    
    public Plant(int row, int col) {
        this.row = row;
        this.col = col;
        growth = 0;
    }
    
    public void grow(int amount) {
        growth += amount;
    }
    
    public boolean isFullyGrown() {
        return growth >= 100;
    }
    
    public static void remove(Class<? extends Plant> plantClass) {
        var rows = Garden.rows;
        var cols = Garden.columns;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (plantClass.isInstance(Garden.gardenGrid[row][col])) {
                    Garden.gardenGrid[row][col] = null;
                }
            }
        }
    }

    public static boolean remove(Class<? extends Plant> plantClass, int row, int col) {
        if (plantClass.isInstance(Garden.gardenGrid[row][col])) {
            Garden.gardenGrid[row][col] = null;
            return true;
        }
        else {
            return false;
        }
    }
    
    
    
    public abstract char getIcon();
}