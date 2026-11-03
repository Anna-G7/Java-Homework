package org.example;

public class Davaleba3 {
    public static void main(String[] args) {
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
    }
}
