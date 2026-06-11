// Rudra Chevdawala
// September 18 2023
// Lab 5 Simple List  

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Lab5 {
 
    public static void main(String[] args) {

        List L = new ArrayList();
        int N;
        
        Scanner input = new Scanner( System.in );
        
       //getting input from the user
        System.out.println("Enter A ");
        N = input.nextInt();
        
        while (N != 0)
        {   L.add(N);
            System.out.println("Enter N -- 0 to stop");
            N = input.nextInt();
        }
        
        printme(L); // calls the function printme
        
       //sorts in reverse order
        Collections.sort(L,Collections.reverseOrder());
        
        printme(L); // calls the function printme
        
       //sorts in descending order
        Collections.sort(L);
        
        printme(L); // calls the function printme
   
     }// of main
     
     //prints out a LIST
     private static void printme(List A)
       {
             
        for (int i=0;i<A.size(); i++) //prints out each element of the list with space in between
         { System.out.print(" " + A.get(i));
          }
         
        System.out.println();
                 
       } // end of printme
} // of Lab5
