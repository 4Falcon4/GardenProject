//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class RunGarden {
    
    public static void main(String[] args) {
        while (true) {
            var fullCommand = System.console().readLine().split(" ");
            Garden.command(fullCommand);
        }
    }
}