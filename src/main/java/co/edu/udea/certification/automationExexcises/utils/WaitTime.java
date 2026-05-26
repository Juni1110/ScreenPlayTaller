package co.edu.udea.certification.automationExexcises.utils;

public class WaitTime {
    private WaitTime() {}

    public static void putWaitTimeOf(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
