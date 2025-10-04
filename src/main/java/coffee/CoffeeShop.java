import coffee.Coffee;
import coffee.Espresso;
import coffee.MilkDecorator;
import coffee.SugarDecorator;

public class CoffeeShop {
    public static void main(String[] args) {
        Coffee espresso = new Espresso();

        espresso = new MilkDecorator(espresso);
        espresso = new SugarDecorator(espresso);

        System.out.println("Order: " + espresso.getDescription());
        System.out.println("Total Cost: " + espresso.getCost() + " Tenge");
    }
}
