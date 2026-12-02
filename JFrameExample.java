package jframe;

import javax.swing.*;

public class JFrameExample {
    public static void main(String[] args) {
        JFrame window = new JFrame("ExampleGUI");
        window.setTitle("Pong Game!");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(400,400);
        window.setVisible(true);
    }
}