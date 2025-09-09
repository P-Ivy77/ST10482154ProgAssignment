/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tv_series;

/**
 *
 * @author RC_Student_lab
 */
import java.util.*;
public class Series {
    private static final Scanner scan = new Scanner(System.in);

private static final ArrayList<SeriesModel> seriesList = new ArrayList<>();

public void captureSeries(){
    System.out.println("CAPTURE A NEW SERIES");
    System.out.println("*************************");
    System.out.print("Enter the id: ");
    String id = scan.nextLine();
    
    System.out.print("Enter the series name: ");
    String name = scan.nextLine();
    
    int age;
    while (true){
        System.out.print("Enter the series age restriction:");
        String input = scan.nextLine();
        
        try{
            age = Integer.parseInt(input);
            if (age >=2 && age <=18){
                break;
            }else{
                System.out.println("Series age does not exist");
                System.out.println("Please re-enter the series age");
            }
        } catch(NumberFormatException e){
            System.out.println("You entered a non-number series age.");
        }
    }
    System.out.print("Enter the number of episodes for " + name + ":");
    int episodes = Integer.parseInt(scan.nextLine());
    
    seriesList.add(new SeriesModel(id,name,age,episodes));
    System.out.println("Well done! Series added successfully!");
}

public void searchSeries(){
    System.out.print("Search series using id:");
    String id = scan.nextLine();
    boolean found = false;
    
    for (SeriesModel m : seriesList){
        if(m.SeriesId.equals(id)){
            System.out.println("Series ID: " + m.SeriesId);
            System.out.println("Series Name: " + m.SeriesName);
            System.out.println("Series Age Restriction; " + m.SeriesAge);
        }
        
    }
    if(!found){
        System.out.println("Series Id:" + id +" was not found");
    }
}
public void updateSeries(){
    System.out.print("Enter the series id to update:"); 
    String id = scan.nextLine();
    
    for(SeriesModel m: seriesList){
        if(m.SeriesId.equals(id)){
            System.out.print("Enter the series name: ");
            m.SeriesName = scan.nextLine();
            
            int age;
            while (true){
        System.out.print("Enter the series age restriction:");
        String input = scan.nextLine();
        
        try{
            age = Integer.parseInt(input);
            if (age >=2 && age <=18){
                break;
            }else{
                System.out.println("Series age does not exist");
                System.out.println("Please re-enter the series age");
            }
        } catch(NumberFormatException e){
            System.out.println("You entered a non-number series age.");
        }
    }
    System.out.print("Enter the number of episodes: ");
    m.SeriesNumberOfEpisodes = Integer.parseInt(scan.nextLine());
    
    
    System.out.println("Well done! Series updated successfully!");
return;
        }
        
    }
}
public void deleteSeries(){
    System.out.print("Enter series id to delete: ");
    String id = scan.nextLine();
    
    for(int i = 0; 1< seriesList.size(); i++){
        if(seriesList.get(1).equals(id)){
            System.out.print("Are you sure you want to delete series " + id +" from the system? Yes (y) to delete");
            String confirm = scan.nextLine();
            
            if(confirm.equalsIgnoreCase("y")){
                seriesList.remove(i);
                System.out.println("Series with series id: " + id + " was deleted!");
            }else{
                System.out.println("Operation cancelled");
            }
            return;
        }
    }
}
public void seriesReport(){
    if(seriesList.isEmpty()){
        System.out.println("No new series was added.");
        return;
    }
    int count =1;
    for (SeriesModel m : seriesList){
            System.out.println("Series " + count);
            System.out.println("Series ID: " + m.SeriesId);
            System.out.println("Series Name: " + m.SeriesName);
            System.out.println("Series Age Restriction; " + m.SeriesAge);
            System.out.println("Number of episodes" + m.SeriesNumberOfEpisodes);
            System.out.println("________________________________________");
}
}
public void ExitSeriesApplication(){
    System.out.println("Closing application..."); 
    System.exit(0);
}
}
