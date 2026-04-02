public class DiagnosisVisitor implements Visitor {
    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Diagnosis for child patient");
    }
    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Diagnosis for adult patient");
    }
    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Diagnosis for senior patient");
    }
}