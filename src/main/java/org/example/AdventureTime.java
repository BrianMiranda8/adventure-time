package org.example;

import org.example.models.StoryStep;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class AdventureTime {
    // todo: create class to show
    static ArrayList<StoryStep> content;
    static void main() {

        loadAdventure();
        homeScreen();



    }

    public static void loadAdventure(){
          ArrayList<StoryStep> steps = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new  FileReader("adventure1.csv"))){
                // read csv and load content into array
                String header = reader.readLine();
                String line;
                while((line = reader.readLine()) != null){
                    String[] lineArray = line.split("\\|");
                    StoryStep storyStep = new StoryStep(Integer.parseInt(lineArray[0]),lineArray[1], lineArray[2], Integer.parseInt(lineArray[3]), lineArray[4], Integer.parseInt(lineArray[5]));

                    steps.add(storyStep);
                }

        } catch (Exception e) {
            // Todo: create logger class
        }
        content = steps;

    }
    
    public static void homeScreen(){
        Scanner scanner = new Scanner(System.in);

        IO.println("Welcome to Adventure Time");
        IO.println("--------------------------");
        IO.println("Press (P) to play");
        IO.println("Press (Q) to quit");
        IO.print("Your Choice: ");
        String choice = scanner.nextLine().toLowerCase();
        
        switch (choice){
            case "p" -> playScreen(1);
            case "q" -> quitGame();
        }
    }

    private static void quitGame() {

    }

    private static void playScreen(int gameId) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < content.size(); i++) {
            StoryStep element = content.get(i);
            if (element.getId() == gameId) {
                IO.println(element.getStoryText());
                IO.println("---------------------");
                IO.println("1) " + element.getOptionText1());
                IO.println("2) " + element.getOptionText2());
                IO.println("Enter Selection: ");
                int selectedID = -1;
                String userInput = scanner.nextLine().toLowerCase();
                switch (userInput){
                    case "1"-> selectedID = element.getOptionText1Id();
                    case "2" -> selectedID = element.getOptionText2Id();
                }

                playScreen(selectedID);
            }
        }
    }





    }

