import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5,100);
        Apple redApple = new Apple(10, 50, Colour.RED_COLOUR);
        Apple greenApple = new Apple(8, 60, Colour.GREEN_COLOUR);
        Food[] items= {meat, redApple, greenApple};
        ShoppingCart shoppingCart = new ShoppingCart(items);
        System.out.println("Общая сумма товаров без скидки: " + shoppingCart.getSumWithoutDiscount());
        System.out.println("Общая сумма товаров со скидкой: " + shoppingCart.getSumWithDiscount());
        System.out.println("Сумма вегетарианских продуктов без скидки: " + shoppingCart.getVegetarianSumWithoutDiscount());

    }
}