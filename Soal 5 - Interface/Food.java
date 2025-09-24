public class Food extends Goods implements Taxable {
    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.05;  // 5% tax
    }

    @Override
    public void displayInfo() {
        System.out.println("Food: " + getName() + ", Price: " + getPrice() + ", Tax: " + calculateTax());
    }
}
