package hust.soict.it1.Lab01;

import java.util.Scanner;

public class Exercise6_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n - i - 1; j++) System.out.print(" ");
            for (int j = 0; j < 2*i + 1; j++) System.out.print("*");
            for (int j = 0; j < n - i - 1; j++) System.out.print(" ");
            System.out.println();
        }
        sc.close();
    }
}
