// Rudra Chevdawala
// September 25 2023
// Lab 6 Definite loops

import java.util.Scanner;
// example of definite loops


class Lab6 {
 
    public static void main(String[] args) {
         
         Scanner input = new Scanner( System.in );
         
         int n;
         int s;
         
         // getting inputs from the user
         System.out.println("Enter N ");
         n = input.nextInt();
         
         System.out.println("Enter Stride ");
         s = input.nextInt();
         
         // an equation for a definite loop in two columns
         for(int i=1; i <= n ; i= i + s)
          {
            for(int j=1; j <= n ; j = j + s)
              {
                System.out.println(i + " " + j);
              } // for j loop
          } // for i loop
   
     }// of main
     
} // of Lab6