package com.example.lab2week12;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WelcomeView {
    private Stage stage;
    private String username;

    public WelcomeView(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public void show() {
        Label welcomeLabel = new Label("Welcome, " + username + "!");

        Button logoutButton = new Button("Log Out");
        logoutButton.setOnAction(e -> {
            LoginView loginView = new LoginView(stage);
            loginView.show();
        });

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(welcomeLabel, logoutButton);

        Scene scene = new Scene(root, 300, 200);
        stage.setTitle("Welcome");
        stage.setScene(scene);
        stage.show();
    }
}