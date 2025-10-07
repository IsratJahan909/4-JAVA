/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.isratbd.problemsolving;

import java.util.Arrays;

/**
 *
 * @author User
 */

//    public class ArraySum {
//    public static void main(String[] args) {
//        int[] array = {2, 4, 6, 8, 10};
//        int sum = 0;
//        
//        System.out.print("The array : " + Arrays.toString(array));
//        
//        for (int n : array) {
//            sum += n;
//        }
//        System.out.println("\nSum: " + sum);
//    }
//
//}


public class ArraySum{

public static void main (String[] args){
int [] array = {2, 4, 9, 1};
int sum = 0;
System.out.print("The array: " + Arrays.toString(array));

for (int n : array){
     sum += n;
}

System.out.println("Sum: " + sum);

}
}