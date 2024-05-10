package edu.ucalgary.oop.GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class MainGui extends JFrame {

    private Controller controller;

    public MainGui(Controller controller) {
        this.controller = controller;
        initUI();
    }

    private void initUI() {
        JButton someButton = new JButton("Click me");
        someButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleButtonAction();
            }
        });
        this.add(someButton);
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        Controller controller = new Controller();
        new MainGui(controller);
    }
}
