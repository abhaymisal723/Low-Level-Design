public class Main {
    public static void main(String[] args) {
        Coffee coffee = new Cappuccino();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.description() + " - " + coffee.cost());
    }
}