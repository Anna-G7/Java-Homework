package org.example;

public class Davaleba1 {
    public static void main(String[] args) {
        double price = 150;

        if (price >= 100) {

            System.out.println("DISCOUNT: 10% --> " + price * 0.9);
        }
        else {
            System.out.println("The price is : " + price);
        }
    }
}
