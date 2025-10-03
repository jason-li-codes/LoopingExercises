package com.pluralsight;

public class WhileDoWhileForLoops {

    public static void main(String[] args) throws InterruptedException{

        // WHILE LOOP
        // initializes a counter variable i
        int i = 1;

        // prints statement while counter is <= 5
        while (i <= 5) {
            System.out.println("I LOVE JAVA (while)");
            i += 1;
        }

        // DO/WHILE LOOP
        // initializes counter variable j
        int j = 1;

        // runs through code once, then checks condition after counter increments
        do {
            System.out.println("I LOVE JAVA (do/while)");
            j += 1;
        } while (j <= 5);

        // FOR LOOP
        // uses k as counter and checks if it is equal to zero to print launch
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
