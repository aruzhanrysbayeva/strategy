package sdp7;

public class BirthdayDiscount implements IDiscountStrategy{
    private float discountRate;
    public BirthdayDiscount(float discountRate){
        this.discountRate=discountRate;
    }
    public void setDiscountRate(float discountRate) {
        this.discountRate = discountRate;
    }
    @Override
    public float applyDiscount(float totalCost) {
        return totalCost*(1-discountRate/100);
    }
}
