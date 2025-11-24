package com.onlinefood.servlet;

public class OrderProcessorThread extends Thread {
    private int orderId;

    public OrderProcessorThread(int orderId) {
        this.orderId = orderId;
        setName("OrderProcessor-" + orderId);
    }

    @Override
    public void run() {
        // Simulate processing with sleep and synchronized block to show concurrency control
        synchronized (OrderProcessorThread.class) {
            try {
                System.out.println(getName() + ": Processing order " + orderId);
                Thread.sleep(2000); // simulate time-consuming kitchen prep
                System.out.println(getName() + ": Finished order " + orderId);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
