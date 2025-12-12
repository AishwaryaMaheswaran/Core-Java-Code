package COREJAVA;
//Strategy Interface
interface DiscountStrategy {
 double applyDiscount(double amount);
}

//Concrete Strategy 1 – No Discount
class NoDiscount implements DiscountStrategy {
 @Override
 public double applyDiscount(double amount) {
     return amount; // No discount
 }
}


class PercentageDiscount implements DiscountStrategy {
 private double percent;

 public PercentageDiscount(double percent) {
     this.percent = percent;
 }

 @Override
 public double applyDiscount(double amount) {
     return amount - (amount * percent / 100);
 }
}

class ThresholdDiscount implements DiscountStrategy {
 private double threshold;
 private double discountAmount;

 public ThresholdDiscount(double threshold, double discountAmount) {
     this.threshold = threshold;
     this.discountAmount = discountAmount;
 }

 @Override
 public double applyDiscount(double amount) {
     if (amount >= threshold) {
         return amount - discountAmount;
     }
     return amount;
 }
}


class DiscountEngine {
 private DiscountStrategy strategy;

 public void setStrategy(DiscountStrategy strategy) {
     this.strategy = strategy;
 }


 public double getFinalAmount(double amount) {
     return strategy.applyDiscount(amount);
 }
}


public class StrategyPatternDemo {
 public static void main(String[] args) {

     DiscountEngine engine = new DiscountEngine();

     double amount = 1000;
     engine.setStrategy(new NoDiscount());
     System.out.println("No Discount: " + engine.getFinalAmount(amount));
     engine.setStrategy(new PercentageDiscount(10));
     System.out.println("10% Discount: " + engine.getFinalAmount(amount));
     engine.setStrategy(new ThresholdDiscount(1000, 200));
     System.out.println("Threshold Discount: " + engine.getFinalAmount(amount));
 }
}

