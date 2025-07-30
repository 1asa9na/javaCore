import java.util.Scanner;
import entities.Task1;
import entities.Task2;
import interfaces.ITask;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ITask task1 = new Task2(sc);
        task1.execute();
    }
}
