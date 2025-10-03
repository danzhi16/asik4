public class BridgePatternDemo {
    public static void main(String[] args) {
        FoodOrder pizzaOrder = new Pizza(new CreditCard());
        FoodOrder burgerOrder = new Burger(new PayPal());
        FoodOrder lasagnaOrder = new Lasagna(new PayPal());

        pizzaOrder.checkout();
        burgerOrder.checkout();
        lasagnaOrder.checkout();
    }
}
