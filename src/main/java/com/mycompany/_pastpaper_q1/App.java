package com.mycompany._pastpaper_q1;

import java.util.Scanner;

public class App 
{
    public static void main(String[] args) 
    {
        Scanner scan  = new Scanner(System.in);
        //1D array (rows) for the cities
        String[] jobs = {"Bathrooms", "Kitchens", "Garden"};

        // 1D array (columns): vehicle types
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun"};

        //populate the 2D array with hardcoded info as the output in the paper does not show "prompt the user to enter..."
         int[][] makeovers = {
            {8, 2, 5},   // January
            {7, 4, 5},   // February
            {5, 5, 2},   // March
            {2, 2, 3},   // April
            {7, 7, 9},   // May
            {7, 8, 5}    // June
        };
        
         //Print out the 2D array
        System.out.println("-----------------------------------------------------------");
        System.out.println("\nHOME MAKEOVER REPORT");
        System.out.println("------------------------------------------------------------");

        // Print headers manually (no for loop here)
        System.out.println("\t\tBathrooms\tKitchens\tGarden");

        // Loop through months (rows)
        for (int i = 0; i < makeovers.length; i++) {
            System.out.print(months[i] + "\t\t");
            for (int j = 0; j < makeovers[i].length; j++) {
                System.out.print(makeovers[i][j] + "\t\t");
            }
            System.out.println();
        }

    System.out.println("--------------------------------------------------------------");
    
    //calculate and print the monthly totals
    System.out.println("\nMonthly Totals");
      
       //Outer loop loops through the cities
       for(int i= 0; i < makeovers.length; i++)
       {
           int total = 0;
           
           //inner loop loops through the vehicle types
           for(int j = 0; j < makeovers[j].length; j++)
           {
               total += makeovers[i][j];  
           } 
           
        System.out.print(months[i] + "\t\t" + total);
        if(total >= 15)
        {
             System.out.print("       ***");
        }
        System.out.println();
           
       }
    }
}

