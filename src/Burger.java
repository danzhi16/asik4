public class Burger extends FoodOrder {
    public Burger(PaymentMethod paymentMethod) {
        super(paymentMethod);
    }

    @Override
    public void checkout() {
        System.out.print("Burger order placed ");
        paymentMethod.pay(8.50);
    }
}
