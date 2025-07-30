package entities;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import interfaces.ITask;

public class Task2 implements ITask {
    final int[] array;
    
    public Task2(Scanner sc) {
        System.out.println("Enter size of array");
        int size = sc.nextInt();
        this.array = new int[size];
        System.out.println("Enter values of array");
        for(int i = 0; i < size; i++) {
            this.array[i] = sc.nextInt();
        }
    }

    @Override
    public void execute() {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < array.length; i++) {
            if(!map.containsKey(array[i])) {
                map.put(array[i], 1);
            } else {
                map.put(array[i], map.get(array[i]) + 1);
            }
        }
        boolean flag = false;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                flag = true;
                System.out.println("Duplicate: " + entry.getKey() + " occurs " + entry.getValue() + " times");
            }
        }
        if(!flag) System.out.println("No duplicates found");
    }
}
