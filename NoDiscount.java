package sdp7;

public class NoDiscount implements IDiscountStrategy{
    @Override
    public float applyDiscount(float totalCost) {
        return totalCost;
    }
}
