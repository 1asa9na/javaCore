import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) {
        ArrayList<Integer> array = new ArrayList<Integer>();
        array.add(0);
        array.add(1);
        array.add(2);
        Collections.shuffle(array);
        System.out.println("Generated indices: " + array.get(0) + ", " + array.get(1) + ", " + array.get(2));

        Thread t1 = new Thread(new FooFirstRunnable());
        Thread t2 = new Thread(new FooSecondRunnable(t1));
        Thread t3 = new Thread(new FooThirdRunnable(t2));
        Thread[] threads = {t1, t2, t3};
        
        for (int i = 0; i < 3; i++) {
            Thread t = threads[array.indexOf(i)];
            t.start();
        }
    }
}
