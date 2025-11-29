package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.example.view.MainView;

public class ChatBot extends Application {
    private BorderPane root;
    private Button button;
    private MainView mainView;


    @Override
    public void start(Stage stage) throws Exception {

        stage.setTitle("Chat Application");
        stage.setOnCloseRequest(event -> System.exit(0));

        root = new BorderPane();
        button = new Button("Start");
        mainView = new MainView(this);

        button.setOnAction(actionEvent -> {
            root.setCenter(mainView.getRoot());
        });

        setStartScene();

        Scene scene = new Scene(root, 400, 400);
        stage.setScene(scene);
        stage.show();
    }


    public void setStartScene() {
        root.setCenter(button);
    }
}