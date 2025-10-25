package sdp7;

public class DiscountContext {
    private IDiscountStrategy strategy;
    public DiscountContext(IDiscountStrategy strategy){
        this.strategy=strategy;
    }
    public void setStrategy(IDiscountStrategy strategy) {
        this.strategy = strategy;
    }
    public float apply(float totalCost){
        return strategy.applyDiscount(totalCost);
    }
}
