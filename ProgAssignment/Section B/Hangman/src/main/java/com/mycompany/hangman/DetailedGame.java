/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hangman;

import java.util.*;


/**
 *
 * @author RC_Student_lab
 */
public class DetailedGame extends Game {
    private Words[] wordBank;
    private Words selectedWord;
    private int maxAttempts;
    private int attemptsLeft;
    private StringBuilder guessedWord;
    private boolean[] guessedLetters = new boolean[26];
    

    public DetailedGame() {
        populateWordBank();
    }

    @Override
    public void start() {
        System.out.println("Welcome to Hangman!");
        String category = selectCategory();

        selectedWord = getRandomWordFromCategory(category);
        String wordText = selectedWord.getText();
        guessedWord = new StringBuilder("_".repeat(wordText.length()));
        attemptsLeft = getAttemptsForDifficulty(selectedWord.getDifficulty());
        maxAttempts = attemptsLeft;
        Arrays.fill(guessedLetters, false);

        System.out.println("You selected: " + category + " (Difficulty: " + selectedWord.getDifficulty() + ")");
        System.out.println("You have " + attemptsLeft + " lives.");

        //3 hints are given if it's easy
        if (selectedWord.getDifficulty().equalsIgnoreCase("easy")) {
            revealHints(wordText, 3);
            System.out.println("You get 3 hints.");
        }

        System.out.println("Word: " + guessedWord);
        playGame();
    }

    private void playGame() {
        while (attemptsLeft > 0 && guessedWord.toString().contains("_")) {
            System.out.println("\nWord: " + guessedWord);
            System.out.println("Attempts left: " + attemptsLeft);
            System.out.print("Guess a letter: ");
            String input = scanner.nextLine().toLowerCase();

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Enter one letter.");
                continue;
            }

            char guess = input.charAt(0);
            if (guessedLetters[guess - 'a']) {
                System.out.println("You already guessed that letter.");
                continue;
            }

            guessedLetters[guess - 'a'] = true;
            boolean correct = false;

            for (int i = 0; i < selectedWord.getText().length(); i++) {
                if (selectedWord.getText().charAt(i) == guess) {
                    guessedWord.setCharAt(i, guess);
                    correct = true;
                }
            }

            if (correct) {
                System.out.println(+guess+ "' is correct");
            } else {
                attemptsLeft--;
                System.out.println(+guess+ "' is worng.");
            }
        }

        if (guessedWord.toString().equals(selectedWord.getText())) {
            end("\nCongratulations, You won!!: " + selectedWord.getText()+ " is right!");
        } else {
            end("\nGame Over, You lost!! " + selectedWord.getText()+" Was the correct word");
        }
    }

    private String selectCategory() {
        String[] categories = {"Province", "Car Brand", "Country"};
        System.out.println("Choose a category:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        int choice = getUserChoice(1, categories.length);
        return categories[choice - 1];
    }

    private int getUserChoice(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            System.out.print("Enter choice (" + min + "-" + max + "): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
        return choice;
    }
//progam randomly selects a word from category
    private Words getRandomWordFromCategory(String category) {
        List<Words> filteredWords = new ArrayList<>();
        for (Words word : wordBank) {
            if (word.getCategory().equalsIgnoreCase(category)) {
                filteredWords.add(word);
            }
        }

        Random rand = new Random();
        return filteredWords.get(rand.nextInt(filteredWords.size()));
    }
    
    //creating how many attempts does each difficulty have
    private int getAttemptsForDifficulty(String difficulty) {
        switch (difficulty.toLowerCase()) {
            case "easy":
                return 8;
            case "medium":
                return 6;
            case "hard":
                return 4;
            default:
                return 6;
        }
    }
// creating hints for the easy level
    private void revealHints(String word, int hintCount) {
        Set<Character> uniqueLetters = new HashSet<>();
        for (char c : word.toCharArray()) {
            uniqueLetters.add(c);
        }

        List<Character> letterList = new ArrayList<>(uniqueLetters);
        Collections.shuffle(letterList);

        int revealed = 0;
        for (char hintLetter : letterList) {
            if (revealed >= hintCount) break;

            guessedLetters[hintLetter - 'a'] = true;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == hintLetter) {
                    guessedWord.setCharAt(i, hintLetter);
                }
            }

            revealed++;
        }
    }
// creating categories with difficulty and the words
    private void populateWordBank() {
        wordBank = new Words[] {
            // Animals (Easy)
            new Words("northerncape", "Province", "Easy"),
            new Words("easterncape", "Province", "Easy"),
            new Words("freestate", "Province", "Easy"),
            new Words("northwest", "Province", "Easy"),
            new Words("mpumalanga", "Province", "Easy"),
            new Words("gauteng", "Province", "Easy"),
            new Words("limpopo", "Province", "Easy"),

            // Fruits (Medium)
            new Words("beijing", "Car Brand", "Medium"),
            new Words("porsche", "Car Brand", "Medium"),
            new Words("volkswagen", "Car Brand", "Medium"),
            new Words("mercedes benz", "Car Brand", "Medium"),
            new Words("peugeot", "Car Brand", "Medium"),
            new Words("renault", "Car Brand", "Medium"),
            new Words("jetour", "Car Brand", "Medium"),

            // Countries (Hard)
            new Words("mauritius", "Country", "Hard"),
            new Words("seychelles", "Country", "Hard"),
            new Words("rwanda", "Country", "Hard"),
            new Words("eswatini", "Country", "Hard"),
            new Words("qatar", "Country", "Hard"),
            new Words("djibouti", "Country", "Hard"),
            new Words("mozambique", "Country", "Hard"),
        };
    }

}
