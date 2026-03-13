class Welcomethread extends Thread {
    public void run() {
        for (int i = 0; i < 30; i++) {
            System.out.println("Thread3: Welcomethread");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("InterruptException: " + e);
            }
        }
    }
}

