package com.example.lab2week12;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RegisterView {
    private Stage stage;

    public RegisterView(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        Label titleLabel = new Label("Register");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");

        Label messageLabel = new Label();

        Button registerButton = new Button("Register");
        Button backButton = new Button("Back");

        registerButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String password = passwordField.getText().trim();
            String confirmPassword = confirmPasswordField.getText().trim();

            if (username.isEmpty()  || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                messageLabel.setText("All fields must be filled.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                messageLabel.setText("Passwords do not match.");
                return;
            }

            if (UserFileManager.usernameExists(username)) {
                messageLabel.setText("Username already exists.");
                return;
            }

            if (UserFileManager.emailExists(email)) {
                messageLabel.setText("Email already exists.");
                return;
            }

            User user = new User(username, password, email);
            UserFileManager.saveUser(user);

            LoginView loginView = new LoginView(stage);
            loginView.show();
        });

        backButton.setOnAction(e -> {
            LoginView loginView = new LoginView(stage);
            loginView.show();
        });

        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(
                titleLabel,
                usernameField,
                emailField,
                passwordField,
                confirmPasswordField,
                registerButton,
                backButton,
                messageLabel
        );

        Scene scene = new Scene(root, 350, 320);
        stage.setTitle("Register");
        stage.setScene(scene);
        stage.show();
    }
}