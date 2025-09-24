public class Toy extends Goods implements Taxable {
    public Toy(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.10;  // 10% tax
    }

    @Override
    public void displayInfo() {
        System.out.println("Toy: " + getName() + ", Price: " + getPrice() + ", Tax: " + calculateTax());
    }
}
