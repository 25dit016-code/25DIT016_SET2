package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {

    public static void main(String[] args) {
        DaySales daySales = new DaySales();

        String[] dineInItems = { "Pizza", "Soup", "Sushi", "Pasta" };
        String[] onlineItems = { "Soup", "Pasta", "Burger", "Pizza" };

        Counter[] counters = {
            new DineInCounter(dineInItems, daySales),
            new OnlineCounter(onlineItems, daySales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (int i = 0; i < counters.length; i++) {
            Counter counter = counters[i];
            totalRejected += counter.getRejected();
            System.out.println(
                counter.getName()
                    + ": "
                    + counter.getBills()
                    + " bill(s), "
                    + counter.getRejected()
                    + " rejected, Rs. "
                    + counter.getAmount()
            );
        }

        System.out.println("Total bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + daySales.getTotal());
    }
}
