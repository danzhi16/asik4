public class Lasagna extends FoodOrder {
    public Lasagna(PaymentMethod paymentMethod) {
        super(paymentMethod);
    }

    @Override
    public void checkout() {
        System.out.print("Lasagna order placed ");
        paymentMethod.pay(10.50);
    }
}