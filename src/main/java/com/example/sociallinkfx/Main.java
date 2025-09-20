package com.example.sociallinkfx;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SocialNetwork network = new SocialNetwork();
        network.loadData();

        try {
            if (!network.isUserExists("Cavid")) {
                network.addUser("Cavid", "pass123");
            }
            if (!network.isUserExists("Aytac")) {
                network.addUser("Aytac", "pass456");
            }

            network.addFriend("Cavid", "Aytac");
            network.sendMessage("Cavid", "Aytac", "Salam, necəsən?");

            System.out.println("\n--- Mesaj tarixçəsi ---");
            network.getMessages("Cavid");

            System.out.println("\n--- Dost silmə ---");
            network.removeFriend("Cavid", "Aytac");

        } catch (UserExistsException e) {
            System.err.println("Xəta baş verdi: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Xəta baş verdi: " + e.getMessage());
        }

        network.saveData();
    }
}
