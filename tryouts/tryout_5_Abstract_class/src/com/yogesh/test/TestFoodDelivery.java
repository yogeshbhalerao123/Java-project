package com.yogesh.test;




import com.yogesh.models.GroceryOrder;
import com.yogesh_utils.FoodOrder;

public class TestFoodDelivery {
    public static void main(String[] args) {
        // Testing Food Order
        System.out.println("--- Food Order Case ---");
        FoodOrder pizzaOrder = new FoodOrder("F101", "Alice", 5);
        pizzaOrder.displayOrderDetails();
        System.out.println("Estimated Delivery Time: " + pizzaOrder.calculateDeliveryTime() + " minutes");

        System.out.println("\n--- Grocery Order Case ---");
        
        // Testing Grocery Order
        GroceryOrder milkOrder = new GroceryOrder("G202", "Bob", 10);
        milkOrder.displayOrderDetails();
        System.out.println("Estimated Delivery Time: " + milkOrder.calculateDeliveryTime() + " minutes");
    }
}
