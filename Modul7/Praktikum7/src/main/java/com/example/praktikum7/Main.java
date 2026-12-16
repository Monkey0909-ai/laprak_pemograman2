package com.example.praktikum7;

import com.example.praktikum7.view.PelangganTab;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        TabPane tabs = new TabPane(new PelangganTab());
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        stage.setScene(new Scene(tabs, 750, 500));
        stage.setTitle("PRAKTIKUM7");
        stage.show();
    }
}