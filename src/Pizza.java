public class Pizza extends FoodOrder {
    public Pizza(PaymentMethod paymentMethod) {
        super(paymentMethod);
    }

    @Override
    public void checkout() {
        System.out.print("Pizza order placed ");
        paymentMethod.pay(12.99);
    }
}
