/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hangman;

/**
 *
 * @author RC_Student_lab
 */
public class Words {
  private final String text;
    private final String category;
    private final String difficulty;

    public Words(String text, String category, String difficulty) {
        this.text = text.toLowerCase();
        this.category = category;
        this.difficulty = difficulty;
    }

    public String getText() {
        return text;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }
  
}
