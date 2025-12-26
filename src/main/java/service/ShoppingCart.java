package service;

import model.Food;

public class ShoppingCart {
    private Food[] food;

    public ShoppingCart(Food[] food) {
        this.food = food;
    }

    public double sumPriceWithoutDiscount() {
        double result = 0;
        for (int i = 0; i < food.length; i++) {
            result += food[i].getAmount() * food[i].getPrice();
        }
        return result;
    }

    public double sumPriceWithDiscount() {
        double result = 0;
        for (int i = 0; i < food.length; i++) {
            result += food[i].getAmount() * food[i].getPrice() * (1 - food[i].getDiscount()/100);
        }
        return result;
    }

    public double sumVegetarianPriceWithoutDiscount() {
        double result = 0;
        for (int i = 0; i < food.length; i++) {
            if (food[i].getIsVegetarian()) {
                result += food[i].getAmount() * food[i].getPrice();
            }
        }
        return result;
    }
}
