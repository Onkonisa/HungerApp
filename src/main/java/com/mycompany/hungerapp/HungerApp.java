/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hungerapp;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class HungerApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Hi what is your name? ");
        String name = sc.nextLine();
        
        System.out.print("Hi " + name + " What is your favorite "+ "meal? ");
        String favMeal = sc.nextLine();
        
        //Priming input => gains us entry inside the loop 
        System.out.println(name + "are you still hungry? ");
        
        String hungry = sc.nextLine().toLowerCase();
        //String SatntizedHungry = eaqualIsIgnore
        
        while(!hungry.equalsIgnoreCase( "yes") &&
        !hungry.equalsIgnoreCase("no")) {
            System.out.println("Please select either Yes or No");
        }
            {System.out.println("You can take another bite of "+ favMeal);
             System.out.println(name + " are you still hungry?");
            }
        System.out.println("You are now full");
    }
}
