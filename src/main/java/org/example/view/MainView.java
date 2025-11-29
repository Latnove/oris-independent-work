package org.example.view;

import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import org.example.ChatBot;
import org.example.CommandHandler;

public class MainView {
    private AnchorPane root;
    private TextArea chatArea;
    private TextField inputField;
    private CommandHandler commandHandler;
    private ChatBot chatBot;

    public MainView(ChatBot chatBot) {
        this.createView();
        this.commandHandler = new CommandHandler();
        this.chatBot = chatBot;
    }

    private void createView() {
        root = new AnchorPane();

        // Область чата (только для чтения)
        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        AnchorPane.setLeftAnchor(chatArea, 10.0);
        AnchorPane.setRightAnchor(chatArea, 10.0);
        AnchorPane.setTopAnchor(chatArea, 10.0);
        AnchorPane.setBottomAnchor(chatArea, 50.0);

        // Поле ввода
        inputField = new TextField();
        AnchorPane.setLeftAnchor(inputField, 10.0);
        AnchorPane.setRightAnchor(inputField, 10.0);
        AnchorPane.setBottomAnchor(inputField, 10.0);
        inputField.setOnAction(event -> sendMessage());

        root.getChildren().addAll(chatArea, inputField);
    }

    public void startMessage() {
        chatArea.appendText("Бот: Введите 'list' для списка команд.\n");
    }

    public AnchorPane getRoot() {
        startMessage();
        return root;
    }

    private void sendMessage() {
        String message = inputField.getText().trim();
        if (message.isEmpty()) return;

        chatArea.appendText("Вы: " + message + "\n");
        inputField.clear();

        if (message.equalsIgnoreCase("quit")) {
            chatArea.appendText("Бот: До свидания!\n");
            chatBot.setStartScene();
            return;
        }

        String response = commandHandler.processCommand(message);
        chatArea.appendText("Бот: " + response + "\n");
    }
}
