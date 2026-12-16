package com.example.praktikum7;

import com.example.praktikum7.view.PelangganTab;
import com.example.praktikum7.view.BukuTab;
import com.example.praktikum7.view.PenjualanTab;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;


public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        TabPane tabs = new TabPane(new PelangganTab(), new BukuTab(), new PenjualanTab());
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        stage.setScene(new Scene(tabs, 750, 500));
        stage.setTitle("PRAKTIKUM7");
        stage.show();
    }
}