package com.codegnan.Day12;
import java.util.*;

public class RowColumnProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                arr[i][j] = sc.nextInt();

        // Row-wise product
        for (int i = 0; i < rows; i++) {
            int product = 1;
            for (int j = 0; j < cols; j++)
                product *= arr[i][j];
            System.out.println("Product of row " + (i + 1) + " = " + product);
        }

        // Column-wise product
        for (int j = 0; j < cols; j++) {
            int product = 1;
            for (int i = 0; i < rows; i++)
                product *= arr[i][j];
            System.out.println("Product of column " + (j + 1) + " = " + product);
        }

        sc.close();
    }
}
