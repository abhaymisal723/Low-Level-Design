public class Cappuccino implements Coffee {
    @Override
    public double cost() {
        return 2.99;
    }
    @Override
    public String description() {
        return "Cappuccino";
    }
}