public class FooThirdRunnable implements Runnable {
    Thread t2;

    public FooThirdRunnable(Thread t2) {
        this.t2 = t2;
    }

    @Override
    public void run() {
        try {
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        new Foo().third();
    }
}
