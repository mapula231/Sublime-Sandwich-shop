/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jsandwichs;

/**
 *
 * @author mapul
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JSandwichs implements ActionListener {

    JFrame frame;

    JComboBox<String> ingredientBox;
    JComboBox<String> breadBox;

    JLabel priceLabel;

    JTextArea outputArea;

    JButton orderButton;

    String[] ingredients = {
            "Chicken - R9",
            "Beef - R10",
            "Veggie - R7"
    };

    String[] breads = {
            "White Bread - R15",
            "Wheat Bread - R16.50",
            "Rye Bread - R17"
    };

    public JSandwichs() {

        // Create Frame
        frame = new JFrame("Sublime Sandwich Shop");

        frame.setSize(400, 350);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLayout(new FlowLayout());

        // Ingredient
        frame.add(new JLabel("Choose Ingredient:"));

        ingredientBox = new JComboBox<>(ingredients);

        frame.add(ingredientBox);

        // Bread
        frame.add(new JLabel("Choose Bread Type:"));

        breadBox = new JComboBox<>(breads);

        frame.add(breadBox);

        // Button
        orderButton = new JButton("Place Order");

        orderButton.addActionListener(this);

        frame.add(orderButton);

        // Price Label
        priceLabel = new JLabel("Price: R0.00");

        frame.add(priceLabel);

        // Text Area
        outputArea = new JTextArea(8, 25);

        outputArea.setEditable(false);

        frame.add(outputArea);

        // Show Frame
        frame.setVisible(true);
    }

@Override
public void actionPerformed(ActionEvent e) {

    String ingredientSelected =
            (String) ingredientBox.getSelectedItem();

    String breadSelected =
            (String) breadBox.getSelectedItem();

    double ingredientPrice = 0;
    double breadPrice = 0;
    double totalPrice = 0;

    String ingredientName = "";

    // Ingredient prices
    if (ingredientSelected.contains("Chicken")) {

        ingredientPrice = 9;
        ingredientName = "Chicken";
    }

    else if (ingredientSelected.contains("Beef")) {

        ingredientPrice = 10;
        ingredientName = "Beef";
    }

    else if (ingredientSelected.contains("Veggie")) {

        ingredientPrice = 7;
        ingredientName = "Veggie";
    }

    // Bread prices
    if (breadSelected.contains("White")) {

        breadPrice = 15;
    }

    else if (breadSelected.contains("Wheat")) {

        breadPrice = 16.50;
    }

    else if (breadSelected.contains("Rye")) {

        breadPrice = 17;
    }

    // Total
    totalPrice = ingredientPrice + breadPrice;

   

    // Display
    priceLabel.setText("Total Price: R" + totalPrice);
    
}
}
    
            


