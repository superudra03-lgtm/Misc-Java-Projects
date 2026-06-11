// This program demonstrates parts of Greatest Common Divisor
// It shows how to calculate the remainder of two integers and also
// how a while loop works with a counting variable

// Algorithm
//   List different variables
//   Add a funcion to read A & B
//   Make an Equation to dictate different values to find the GCD
//   Print GCD
//   Run & Compile the Program
//   Enter Values and recieve the answer
//
//  Rudra Chevdawala
//  September 4 2023
//  Lab 3 GCD


import java.util.Scanner;

class GCD {
 
    public static void main(String[] args) {
       
       int A;
       int B;
       int R;
       int T;
       
       Scanner input = new Scanner( System.in );
       
       System.out.println("Enter A ");
       A = input.nextInt();
       
       System.out.println("Enter B ");
       B = input.nextInt();
       
       if (B > A)
         {
            T = A;
            A = B;
            B = T;
         } // of if
         // we know A is larger than B
         while ( B > 0)
         {   R = A % B;
             A = B;
             B = R;
         } // of while
         
       System.out.println("Greatest Common Divsior " + A );
       
     }// of main
} // of class GCD

