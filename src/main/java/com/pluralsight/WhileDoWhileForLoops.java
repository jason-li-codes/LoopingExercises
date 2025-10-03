package com.pluralsight;

public class WhileDoWhileForLoops {

    public static void main(String[] args) throws InterruptedException{

        int i = 1;

        while (i <= 5) {
            System.out.println("I LOVE JAVA (while)");
            i += 1;
        }

        int j = 1;

        do {
            System.out.println("I LOVE JAVA (do/while)");
            j += 1;
        } while (j <= 5);


        for (int k = 10; k >= 0; k--) {
            if (k == 0) {
                System.out.println("LAUNCH!");
                continue;
            }
            System.out.println(k);
            Thread.sleep(1000);
        }

    }
}
