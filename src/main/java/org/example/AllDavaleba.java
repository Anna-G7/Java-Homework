package org.example;

public class AllDavaleba {
    public static void main(String[] args) {
        {
//        Davaleba1:

            double price = 150;

            if (price >= 100) {

                System.out.println("DISCOUNT: 10% --> " + price * 0.9);
            }
            else {
                System.out.println("The price is : " + price);
            }
        }
//        Davaleba2:

        String username = "Anna";
        String password = "ana1234";

        if (username.equals("Anna") && password.equals("ana1234")) {
            System.out.println("Login successful");
        }
        else {
            System.out.println("Invalid username or password");
        }

//        Davaleba3:

        int[] testResults = {1, 0, 1, 1, 0};
        int p = 0;
        int f = 0;

        for (int i = 0; i < testResults.length; i++){
            if(testResults[i] == 1){
                p++;
            }
            else{
                f++;
            }
        }
        System.out.println("Passed: " + p);
        System.out.println("Failed: " + f);


//        Davaleba4:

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

//        Davaleba5:

        String txt = "JAVA does not JOKE!";
        int count = 0;

        for (int i = 0; i < txt.length(); i++){
            if (txt.charAt(i) == 'a' || txt.charAt(i) == 'A' ||
                    txt.charAt(i) == 'e' || txt.charAt(i) == 'E' ||
                    txt.charAt(i) == 'i' || txt.charAt(i) == 'I' ||
                    txt.charAt(i) == 'o' || txt.charAt(i) == 'O' ||
                    txt.charAt(i) == 'u' || txt.charAt(i) == 'U') {
                count++;
            }
        }
        System.out.println("ხმოვნების რაოდებობა: " + count);

        int leng = txt.length();

        System.out.println("ტექსტის სიგრძე: " + leng);

        if (leng % 2 == 0) {
            System.out.println("ლუწი");
        }
        else{
            System.out.println("კენტი");
        }

    }
}
