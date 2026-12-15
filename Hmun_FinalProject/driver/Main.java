/***************************************************************
* Name        : Music and Songs Track Manager (Main Driver)
* Author      : Lai Hmun
* Created     : 12/14/2026
* Course      : CIS 171 - Java
* Version     : 1.0
* OS          : Windows 11
* IDE         : Visual Studio Code / Eclipse
* Copyright   : This is my own original work based on
*               specifications issued by our instructor
* Description : Console menu driver that loads songs from songs.txt,
*               allows viewing, adding, searching, sorting, and removing
*               tracks, and saves updates back to songs.txt on exit.
* Academic Honesty: I attest that this is my original work.
* I have not used unauthorized source code, either modified or
* unmodified. I have not given other fellow student(s) access
* to my program.
*
* Sources & AI Assistance Credit:
* - Course materials and rubric specifications from CIS171 (Fall 2026).
* - AI Chat Assistance (Google Gemini) used for structuring boilerplate
*   methods, input validation loops, and JUnit 5 test cases.
***************************************************************/
package driver;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlaylistManager manager = new PlaylistManager();

        System.out.println("=== Music and Songs Track Manager ===");
        manager.loadSongsFromFile();

        int choice = 0;
        do {
            printMenu();
            System.out.print("Enter your choice (1-7): ");
            String input = scanner.nextLine().trim();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- All Saved Songs ---");
                    manager.displaySongs(manager.getSongs());
                    break;

                case 2:
                    addNewSongFlow(scanner, manager);
                    break;

                case 3:
                    System.out.print("Enter title, artist, or album to search: ");
                    String keyword = scanner.nextLine();
                    ArrayList<Song> results = manager.searchSongs(keyword);
                    System.out.println("\n--- Search Results ---");
                    manager.displaySongs(results);
                    break;

                case 4:
                    manager.sortByArtist();
                    System.out.println("Playlist sorted by Artist (A-Z).");
                    manager.displaySongs(manager.getSongs());
                    break;

                case 5:
                    manager.sortByYear();
                    System.out.println("Playlist sorted by Release Year.");
                    manager.displaySongs(manager.getSongs());
                    break;

                case 6:
                    System.out.print("Enter the exact song title to remove: ");
                    String removeTitle = scanner.nextLine();
                    if (manager.removeSongByTitle(removeTitle)) {
                        System.out.println("Removed \"" + removeTitle + "\" from your playlist.");
                    } else {
                        System.out.println("Song not found.");
                    }
                    break;

                case 7:
                    manager.saveSongsToFile();
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Please choose a valid option (1-7).");
            }
        } while (choice != 7);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nMenu Options:");
        System.out.println("1. View All Songs");
        System.out.println("2. Add a New Song");
        System.out.println("3. Search Songs");
        System.out.println("4. Sort Songs by Artist");
        System.out.println("5. Sort Songs by Year");
        System.out.println("6. Remove a Song");
        System.out.println("7. Save and Exit");
    }

    private static void addNewSongFlow(Scanner scanner, PlaylistManager manager) {
        System.out.print("Enter song title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter artist name: ");
        String artist = scanner.nextLine().trim();

        System.out.print("Enter album name: ");
        String album = scanner.nextLine().trim();

        int year = 0;
        boolean validYear = false;
        while (!validYear) {
            System.out.print("Enter release year: ");
            try {
                year = Integer.parseInt(scanner.nextLine().trim());
                if (year > 0 && year <= 2026) {
                    validYear = true;
                } else {
                    System.out.println("Please enter a valid year.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid year. Please enter digits (e.g., 2024).");
            }
        }

        manager.addSong(new Song(title, artist, album, year));
        System.out.println("Added \"" + title + "\" by " + artist + "!");
    }
}
