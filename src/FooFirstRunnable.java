public class FooFirstRunnable implements Runnable {
    @Override
    public void run() {
        new Foo().first();
    }
}
