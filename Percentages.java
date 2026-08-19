/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 25022726
 */
public class Percentages {

    public static void main(String[] args) {
        double num1 = 2.0;
        double num2 = 5.0;

        computePercent(num1, num2);
        computePercent(num2, num1);
    }

    public static void computePercent(double a, double b) {
        double percent = (a / b) * 100;
        System.out.println(a + " is " + percent + " percent of " + b);
    }
}
