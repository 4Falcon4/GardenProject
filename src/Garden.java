public class Garden {
    public static int rows;
    public static int columns;
    public static Plant[][] gardenGrid;
    
    public static void command(String[] fullCommand) {
        var command = fullCommand[0].toLowerCase();

        switch (command) {
            case "rows:":
                rows = Integer.parseInt(fullCommand[1]);
                break;
            case "columns:":
                columns = Integer.parseInt(fullCommand[1]);
                break;
            case "plant":
                break;
            case "print":
                break;
            case "harvest":
                Plant.remove(Vegetable.class);
        }
    }
    
    private static void printGrid() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (gardenGrid[i][j] == null) {
                    System.out.print(".");
                }
                else {
                    System.out.print(gardenGrid[i][j].getIcon());
                }
            }
            System.out.println();
        }
    }
}
