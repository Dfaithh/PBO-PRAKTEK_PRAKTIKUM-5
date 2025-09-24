public class Main {
    public static void main(String[] args) {
        Goods g1 = new Food("Bread", 20000);
        Goods g2 = new Toy("Lego", 150000);
        Goods g3 = new Book("Java Programming", 100000);

        g1.displayInfo();
        g2.displayInfo();
        g3.displayInfo();
    }
}
