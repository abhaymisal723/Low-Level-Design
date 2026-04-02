class CoffeeBeverage extends Beverage{
    @Override
    public void brew() {
        System.out.println("Brewing the coffee");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding sugar and milk in coffee");
    }
}