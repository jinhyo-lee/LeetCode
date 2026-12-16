package leetcode;

import java.util.concurrent.CountDownLatch;

public class Foo {
    private final CountDownLatch done1 = new CountDownLatch(1);
    private final CountDownLatch done2 = new CountDownLatch(1);

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        done1.countDown();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        done1.await();
        printSecond.run();
        done2.countDown();
    }

    public void third(Runnable printThird) throws InterruptedException {
        done2.await();
        printThird.run();
    }

    /*private final Semaphore run2 = new Semaphore(0);
    private final Semaphore run3 = new Semaphore(0);

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        run2.release();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        run2.acquire();
        printSecond.run();
        run3.release();
    }

    public void third(Runnable printThird) throws InterruptedException {
        run3.acquire();
        printThird.run();
    }*/
}
