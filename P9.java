class Philosopher extends Thread {
    private int id;
    private Object leftFork;
    private Object rightFork;
    public Philosopher(int id, Object leftFork, Object rightFork) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
    }
    public void run() {
        try {
            while (true) {
                System.out.println("Philosopher " + id + " is thinking");
                Thread.sleep(1000);
                if (id == 4) {
                    synchronized (rightFork) {
                        synchronized (leftFork) {
                            eat();
                        }
                    }
                } else {
                    synchronized (leftFork) {
                        synchronized (rightFork) {
                            eat();
                        }
                    }
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    private void eat() throws InterruptedException {
        System.out.println("Philosopher " + id + " is eating");
        Thread.sleep(1000);
    }
}
public class P9 {
    public static void main(String[] args) {
        Object[] forks = new Object[5];
        for (int i = 0; i < 5; i++) {
            forks[i] = new Object();
        }
        for (int i = 0; i < 5; i++) {
            Object left = forks[i];
            Object right = forks[(i + 1) % 5];
            new Philosopher(i, left, right).start();
        }
    }
}