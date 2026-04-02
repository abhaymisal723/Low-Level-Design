public abstract class Approver {
    protected Approver nextApprover;
    public void nextApprover(Approver approver) {
        this.nextApprover = approver;
    }
    public abstract void processLeaveRequest(int days);
}

