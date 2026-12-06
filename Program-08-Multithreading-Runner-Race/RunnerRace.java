
class Runner extends Thread {
    private final String runnerName;
    private final int delay;

    static boolean winnerDeclared = false;
    static final Object lock = new Object();

    Runner(String runnerName, int delay) {
        this.runnerName = runnerName;
        this.delay = delay;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                System.out.println(runnerName + " interrupted.");
                return;
            }

            System.out.println(runnerName + " : " + i);
        }

        synchronized (lock) {
            System.out.println(runnerName + " Finished!");

            if (!winnerDeclared) {
                winnerDeclared = true;
                System.out.println(runnerName + " Wins the Race!");
            }
        }
    }
}

public class RunnerRace {
    public static void main(String[] args) {
        Runner runnerA = new Runner("Runner A", 500);
        Runner runnerB = new Runner("Runner B", 500);

        runnerA.start();
        runnerB.start();
    }
}
