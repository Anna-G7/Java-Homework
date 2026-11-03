package org.example;

public class Davaleba5 {
    public static void main(String[] args) {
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
