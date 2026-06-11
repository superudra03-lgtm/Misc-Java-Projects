//  Rudra Chevdawala
//  October 9 2023
//  Lab 8 Convert a positive integer into a binary number
//  Solved by coding in binary conversion method, input an integer, and to print the decimal and binary values.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator; /// ************************From LAB5
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Lab8 {
 
    public static void main(String[] args) {
       
       int N;
       int R;
       List L = new ArrayList(); /// ************************From LAB5
       
       
       Scanner input = new Scanner( System.in );
       
       //make an integer as input to convert to binary
       System.out.println("Enter a number ");
       N = input.nextInt();
       
       System.out.println("Decimal: " + N);
       
       //does the binary conversion
       //finds the remainders of numbers through division by 2 until 0 remainder 1
         while ( N > 0)
         {   R = N % 2;
             N = N / 2;
             
             L.add(0,R);
         } // of while
         
         //prints out the binary number
         System.out.print("Binary: ");
         for (int i=0; i < L.size(); i++)
             System.out.print(L.get(i));
             
        System.out.println();

       
     }// of main
} // of class Lab8

