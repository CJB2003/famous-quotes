package com.pluralsight;
import java.util.*;

public class Quotes {
    static Scanner myScanner = new Scanner(System.in);
    public static void main(String[] args) {
        String[] favoriteQuotes = {
                "Quote1",
                "Quote2",
                "Quote3",
                "Quote4",
                "Quote5",
                "Quote6",
                "Quote7",
                "Quote8",
                "Quote9",
                "Quote10"
        };

        while(true) {
            try {

                System.out.print("Pick a quote (select #1 - #10): ");
                int index = myScanner.nextInt();

                index--;

                System.out.println(favoriteQuotes[index]);
            } catch (Exception e) {
                System.out.println("Your number was out of the range!");
                e.printStackTrace();
            }
            System.out.println("Do you want to see another saying?");

            myScanner.close();
        }
    }
}
