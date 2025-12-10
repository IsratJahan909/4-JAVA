import java.util.Arrays;

public class Test {

    public static void main(String[] args) {
        // Employee emp1 = new Employee();
        // emp1.id = 50L;
        // emp1.name = "Khalid";
        // emp1.salary = 100000;
        // emp1.designation = "HR";

        // Employee emp2 = new Employee(60L, "Mamun", "MAN", 50000);
        // Employee emp3 = new Employee( "Hasan", "MAN", 50000);

        // double salary1 = emp1.getSalary();
        // double salary2 = emp2.getSalary();
        // System.out.println("\nemp1Salary = " + salary1 + ", emp2Salary = " +
        // salary2);

        // double emp1Tax = Employee.calculateTax(salary1, 10);
        // double emp2Tax = Employee.calculateTax(salary2, 20);
        // System.out.println("\nemp1Tax = " + emp1Tax + ", emp2Tax = " + emp2Tax);

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] != arrCopy[i]) {
        // return false;
        // }
        // }
        // return true;
        int[] arr = { 1, 2, 3, 4, 5, 2 };
        // Arrays.sort(arr);
        int sm = getSecondMax(arr);
        System.out.println("Second Max = " + sm);
        System.out.println("isSorted = " + isSorted(arr));
    }

    public static boolean isSorted(int[] abc) {
        for (int i = 0; i < abc.length - 1; i++) {
            if (abc[i] > abc[i + 1]) {
                return false;
            }
        }
        return true;
    }

    // public static boolean isSorted(int[] abc) {
    // int[] arrCopy = Arrays.copyOf(abc, abc.length);
    // Arrays.sort(arrCopy);
    // return Arrays.equals(arrCopy, abc);
    // }

    public static int getSecondMax(int[] array) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                secondMax = max;
                max = array[i];
            } else if (array[i] > secondMax && array[i] != max) {
                secondMax = array[i];
            }
        }

        if (secondMax != Integer.MIN_VALUE) {
            return secondMax;
        }
        return 0;
    }

}
