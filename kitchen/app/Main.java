package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();

        String[] dineInItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters = {
            new DineInCounter(dineInItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (Counter counter : counters) {
            totalRejected += counter.getRejected();
            System.out.println(String.format(
                "%s: %d bill(s), %d rejected, Rs. %d",
                counter.getName(),
                counter.getBills(),
                counter.getRejected(),
                counter.getAmount()
            ));
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
