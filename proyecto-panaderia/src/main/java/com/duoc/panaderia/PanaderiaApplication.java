package com.duoc.panaderia;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PanaderiaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PanaderiaApplication.class.getResource("producto-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 680);
        stage.setTitle("Mantenedor de panadería y pastelería");
        stage.setScene(scene);
        stage.show();
    }
}
