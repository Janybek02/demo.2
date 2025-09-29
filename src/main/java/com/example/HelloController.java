package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.PrintWriter;
import java.net.Socket;

public class HelloController {

    @FXML
    private Button sendButton;

    @FXML
    protected void initialize() {
        sendButton.setOnAction(e -> sendAlert());
    }

    private void sendAlert() {
    try (Socket socket = new Socket("172.20.10.2", 5000)) { // ← Server's IP
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println("ALERT");
        System.out.println("ALERT sent to server on 192.168.1.100:5000");
    } catch (Exception e) {
        System.err.println("Failed to send alert: " + e.getMessage());
        e.printStackTrace();
    }
}
}
