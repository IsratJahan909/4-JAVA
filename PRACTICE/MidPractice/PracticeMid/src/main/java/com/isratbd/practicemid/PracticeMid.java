/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.isratbd.practicemid;

import java.util.*;

/**
 *
 * @author User
 */
public class PracticeMid {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input your number separated by commas");
        String input = scanner.nextLine();

        String[] numbers = input.split(",");

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (String number : numbers) {
            int num = Integer.parseInt(number.trim());

            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }

        }
        System.out.println("Lowest number:" + min);
        System.out.println("Highest number:" + max);
        scanner.close();
    }
}
