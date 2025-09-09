/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tv_series;

/**
 *
 * @author RC_Student_lab
 */
import java.util.*;
public class TV_Series {
private static final Scanner input = new Scanner(System.in);
private static Series series = new Series();

    public static void main(String[] args) {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("****************************");
        System.out.println("Enter (1) for menu or any key to exit application");
        int start = input.nextInt();
        input.nextLine();
                
                if (start==1){
                    runMenu();
                }else{
                    System.out.println("Goodbye.");
                }
                
    }
    
        private static void runMenu(){
       while(true){
           System.out.println("Please select one of the following menu items:");
           System.out.println("(1) Capture a new series");
           System.out.println("(2) Search for a series");
           System.out.println("(3) Update series age restriction");
           System.out.println("(4) Delete a series");
           System.out.println("(5) Print series - 2025");
           System.out.println("(6) Exit Application");
           
           int choice = input.nextInt();
           input.nextLine();
           
           switch(choice){
               case 1-> series.captureSeries();
               case 2-> series.searchSeries();
               case 3-> series.updateSeries();
               case 4-> series.deleteSeries();
               case 5-> series.seriesReport();
               case 6-> series.ExitSeriesApplication();
               default-> System.out.println("Invaild option");
           }
           
       }
    }
}
