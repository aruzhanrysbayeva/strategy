package sdp7;

public class Main {
    public static void main(String[] args){
        float totalCost=20000;
        DiscountContext context=new DiscountContext(new BirthdayDiscount(15));
        System.out.println("Total cost of order (birthday discount):"+context.apply(totalCost));
        DiscountContext context1=new DiscountContext(new StudentDiscount(10));
        System.out.println("Total cost of order (student discount):"+context1.apply(totalCost));
        DiscountContext context2=new DiscountContext(new NoDiscount());
        System.out.println("Total cost of order (no discount):"+context2.apply(totalCost));
    }
}
