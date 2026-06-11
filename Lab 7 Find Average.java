// Rudra Chevdawala
// October 2 2023
// Lab 7 Find Average

// This program calculates any values to give the sum and average
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner; // load the scanner utility

class Lab7 {
 
    public static void main(String[] args) {

        double n;
        double sum=0.0;
        Scanner input = new Scanner( System.in );  //define the scanner
         
        List L = new ArrayList();
       
        n=1.0;
        // read in the floats
        while ( n != 0.0 )
          {
             System.out.println("Please input a number");
             n = input.nextDouble();
             if ( n != 0.0) L.add(n);
             System.out.println("read in " + n);
          
          }
          
          // an equation of finding the sum and average of the numbers you entered
        for (int i=0; i< L.size(); i= i+1)
         {
           System.out.println( (i+1) + " " + L.get(i));
           sum = sum + (double) L.get(i);
         }
           // prints out the sum and average   
         System.out.println("SUM: " + sum);
         System.out.println("Average: " + sum/L.size() );     
               
     }// of main
     
   } // of Lab7