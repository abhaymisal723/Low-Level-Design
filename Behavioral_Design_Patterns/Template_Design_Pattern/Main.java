public class Main {
    public static void main(String[] args) {
        CoffeeBeverage coffee = new CoffeeBeverage();
        Beverage tea = new TeaBeverage();
        coffee.PrepareRecipe();
        tea.PrepareRecipe();
    }
}