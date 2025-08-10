public class FooSecondRunnable implements Runnable {
    Thread t1;
    public FooSecondRunnable(Thread t1) {
        this.t1 = t1;
    }

    @Override
    public void run() {
        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        new Foo().second();
    }
}
