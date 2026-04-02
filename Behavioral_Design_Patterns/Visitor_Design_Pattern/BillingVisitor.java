public class BillingVisitor implements Visitor {
    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Billing for child patient");
    }
    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Billing for adult patient");
    }
    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Billing for senior patient");
    }
}