import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Food[] food = {
                new Meat(5, 100),
                new Apple(10, 50, Colour.COLOR_RED),
                new Apple(8, 60, Colour.COLOR_GREEN)
        };

        ShoppingCart shoppingCart = new ShoppingCart(food);
        System.out.println(shoppingCart.sumPriceWithoutDiscount());
        System.out.println(shoppingCart.sumPriceWithDiscount());
        System.out.println(shoppingCart.sumVegetarianPriceWithoutDiscount());
    }

}