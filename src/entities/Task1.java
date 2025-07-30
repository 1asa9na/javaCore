package entities;

import java.util.Scanner;
import interfaces.ITask;

public class Task1 implements ITask {
    final Scanner sc;
    final int[] array;
    final int number;

    public Task1(Scanner sc) {
        this.sc = sc;
        System.out.println("Enter size of array");
        int size = sc.nextInt();
        System.out.println("Enter values of array");
        this.array = new int[size];
        for(int i = 0; i < size; i++) this.array[i] = sc.nextInt();
        System.out.println("Enter target number");
        this.number = sc.nextInt();
    }
    
    @Override
    public void execute() {
        for(int i = 0; i < array.length; i++) {
            for(int j = i + 1; j < array.length; j++) {
                if(array[i] + array[j] == number) {
                    System.out.println("Pair found: " + array[i] + ", " + array[j]);
                    return;
                }
            }
        }
    }
}
