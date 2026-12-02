package jframe;

import javax.swing.*;

public class JFrameExample {
    public static void main(String[] args) {
        JFrame window = new JFrame("ExampleGUI");
        window.setTitle("Pong Game!");
        window.setSize(400,400);
        window.setVisisble(true);
    }
}