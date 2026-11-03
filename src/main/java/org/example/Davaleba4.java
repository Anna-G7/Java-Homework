package org.example;

public class Davaleba4 {
    public static void main(String[] args) {
        String statusOfDelivery = "NEW";

        switch (statusOfDelivery) {
            case "NEW":
                System.out.println("Order received");
                break;
            case "PROCESSING":
                System.out.println("Order is being prepared");
                break;
            case "SHIPPED":
                System.out.println("Order is on the way");
                break;
            case "DELIVERED":
                System.out.println("Order delivered");
                break;
            default:
                System.out.println("Unknown status");
        }
    }
}
