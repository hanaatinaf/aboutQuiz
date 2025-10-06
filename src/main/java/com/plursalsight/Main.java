package com.plursalsight;


public class Main {
    public static void main(String[] args) {
        //int x = 5;
        // int y = ++x;
        //System.out.println(y);

        String s1 = "hello world";
        System.out.println(s1.toUpperCase());

        int x = 10;
        if (x < 5){
            System.out.println("Low");

        } else if (x< 15) {
            System.out.println("Medium");

        }
        else System.out.println("High");
        int y = 5;
        System.out.println(y++);






        /*int[] array = new int[4];
        String s2 = "hello";
        String s3 = "HELLO";
        System.out.println(s2.equals(s3));*/

        String s2 = "Java";

        String s3 = "Java";

        String s4 = new String("Java");

        System.out.println(s1 == s2);

        System.out.println(s1 == s3);

        System.out.println(s1.equals(s3));

        int c = 50;

        if (c == 50) {

            System.out.println("x is equal to 50");

        } else {

            System.out.println("x is not equal to 50");

        }
        for (int i = 0; i < 5; i++) {

            if (i == 2) {

                continue;

            }

            System.out.print(i + " ");

        }
        int i = 10;

        while (i > 0) {

            System.out.print(i + " ");

            i -= 2;

        }
        //int m = 5;

        //m += 3;
       // System.out.println(m);
        System.out.println("+++++++");
        int m = 9;

        if (m++ < 10) {

            System.out.println("Low");

        } else {

            System.out.println("High");

        }










    }
}