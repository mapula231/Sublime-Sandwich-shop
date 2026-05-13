/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mapul
 */

public class Sandwich {

    protected String ingredient;
    protected String breadType;
    protected double price;

    public Sandwich(String ingredient,
                    String breadType,
                    double price) {

        this.ingredient = ingredient;
        this.breadType = breadType;
        this.price = price;
    }

    public String getDetails() {

        return "Ingredient: " + ingredient +
               "\nBread: " + breadType +
               "\nPrice: R" + price;
    }
}
    

