public class Main {
    public static void main(String[] args) {
        Patient childPatient = new ChildPatient();
        Patient adultPatient = new AdultPatient();
        Patient seniorPatient = new SeniorPatient();
        Visitor diagnosisVisitor = new DiagnosisVisitor();
        Visitor billingVisitor = new BillingVisitor();
        childPatient.accept(diagnosisVisitor);
        childPatient.accept(billingVisitor);
        adultPatient.accept(diagnosisVisitor);
        adultPatient.accept(billingVisitor);
        seniorPatient.accept(diagnosisVisitor);
        seniorPatient.accept(billingVisitor);
    }
}
