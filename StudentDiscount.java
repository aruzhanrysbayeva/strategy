package sdp7;

public class StudentDiscount implements IDiscountStrategy{
    private float discountRate;
    public StudentDiscount(float discountRate){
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
