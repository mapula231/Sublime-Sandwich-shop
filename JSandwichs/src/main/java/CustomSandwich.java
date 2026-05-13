/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mapul
 */

public class CustomSandwich extends Sandwich {

    public CustomSandwich(String ingredient,
                          String breadType,
                          double price) {

        super(ingredient, breadType, price);
    }

    @Override
    public String getDetails() {

        return "Custom Sandwich" +
               "\nIngredient: " + ingredient +
               "\nBread: " + breadType +
               "\nPrice: R" + price;
    }
}
