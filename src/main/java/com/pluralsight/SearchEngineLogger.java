package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SearchEngineLogger  {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        launching();

        boolean running = true;
        while (running) {
            System.out.print("Enter search term (X to exit): ");
            String searchTerm = scanner.nextLine();

            if (searchTerm.equalsIgnoreCase("X")) {
                exit();
                running = false;
            }else{
                search(searchTerm);

            }
        }



    }


        public static void logAction (String action) throws IOException {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDate = now.format(formatter);
            BufferedWriter bw = new BufferedWriter(new FileWriter("src/main/resources/logs.txt", true));
            bw.write(formattedDate + " " + action);
            bw.newLine();
            bw.close();
        }

        public static void launching() throws IOException {
        logAction("launch");
        }
        public static void exit() throws IOException {
            logAction("exit");
        }

        public static void search(String searchTerm) throws IOException {
        logAction("search: " + searchTerm);
        }






}
