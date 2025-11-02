package com.codegnan.Day12;

import java.util.*;

public class RowWiseSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                arr[i][j] = sc.nextInt();

        for (int i = 0; i < rows; i++) {
            int rowSum = 0;
            for (int j = 0; j < cols; j++)
                rowSum += arr[i][j];
            System.out.println("Sum of row " + (i + 1) + " = " + rowSum);
        }

        sc.close();
    }
}
