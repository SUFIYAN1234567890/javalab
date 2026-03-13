class Goodmorning extends Thread {
    public void run() {
        for (int i = 0; i < 30; i++) {
            System.out.println("Thread1: Goodmorning");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("InterruptException: " + e);
            }
        }
    }
}

