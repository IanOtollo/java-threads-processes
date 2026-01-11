public class ThreadExample extends Thread {
    private String threadName;
    
    public ThreadExample(String name) {
        this.threadName = name;
    }
    
    @Override
    public void run() {
        System.out.println(threadName + " starting execution...");
        
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(threadName + " - Count: " + i);
                
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println(threadName + " interrupted.");
        }
        
        System.out.println(threadName + " finished execution.");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Basic Thread Example ===\n");
        
        
        ThreadExample thread1 = new ThreadExample("Thread-1");
        ThreadExample thread2 = new ThreadExample("Thread-2");
        ThreadExample thread3 = new ThreadExample("Thread-3");
        
        
        thread1.start();
        thread2.start();
        thread3.start();
        
        System.out.println("\nAll threads started. They will run concurrently.\n");
    }
}