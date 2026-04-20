package com.example.lab2week12;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class UserFileManager {
    private static final String FILE_NAME = "users.txt";

    public static boolean checkLogin(String username, String password) {
        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String savedUsername = parts[0].trim();
                    String savedPassword = parts[1].trim();

                    if (savedUsername.equals(username) && savedPassword.equals(password)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static boolean usernameExists(String username) {
        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String savedUsername = parts[0].trim();
                    if (savedUsername.equals(username)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static boolean emailExists(String email) {
        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String savedEmail = parts[2].trim();
                    if (savedEmail.equals(email)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static void saveUser(User user) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(user.getUsername() + " | " + user.getPassword() + " | " + user.getEmail());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}