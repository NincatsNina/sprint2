package service;

import model.Food;

public class ShoppingCart {
    private Food[] items;
    public ShoppingCart(Food[] items){
        this.items= items;
    }
    public double getSumWithoutDiscount(){
        double sum = 0;
        for (Food item : items) {
            sum += item.getAmount()* item.getPrice();
        }
        return sum;
    }
    public double getSumWithDiscount(){
        double sum = 0;
        for (Food item : items) {
            double price = item.getAmount()*item.getPrice();
            sum += price - (price * item.getDiscount() / 100);
        }
        return sum;
    }
    public double getVegetarianSumWithoutDiscount(){
        double sum = 0;
        for (Food item : items) {
            if (item.isVegetarian()) {
                sum += item.getAmount()*item.getPrice();
            }
        }
        return sum;
    }
}
