public abstract class FoodOrder {
    protected PaymentMethod paymentMethod;

    public FoodOrder(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public abstract void checkout();
}