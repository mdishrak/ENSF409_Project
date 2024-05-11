package edu.ucalgary.oop.GUI;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.awt.*;

public class MainGui extends JFrame {
    private JTextField inputField;
    private JTextArea outputArea;
    private JButton submitButton;

    public MainGui() {
//        button = new JButton("Click me");
//        button.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                System.out.println("Button clicked");
//            }
//        });
//        add(button);

        ///////// re-code MainGui
        setLayout(new BorderLayout());

        inputField = new JTextField();
        add(inputField, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        submitButton = new JButton("Submit");
        add(submitButton, BorderLayout.SOUTH);

        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void display() {
        setVisible(true);
    }


    public String getInput() {
        return inputField.getText();
    }

    public void clearInput() {
        inputField.setText("");
    }

    public void appendOutput(String text) {
        outputArea.append(text + "\n");
    }

    public void setSubmitAction(Runnable action) {
        submitButton.addActionListener(e -> action.run());
    }

}
