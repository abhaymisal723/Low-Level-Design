class TeaBeverage extends Beverage {
    @Override
    public void brew() {
        System.out.println("Brewing the tea");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding lemon in the tea");
    }
}