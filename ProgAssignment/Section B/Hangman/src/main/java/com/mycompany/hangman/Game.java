/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hangman;

/**
 *
 * @author RC_Student_lab
 */
import java.util.*;
public class Game {
    protected Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println("Starting the game...");
    }

    public void end(String message) {
        System.out.println(message);
    }
}
