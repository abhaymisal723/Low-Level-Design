public class Director extends Approver {
    @Override
    public void processLeaveRequest(int days) {
        if (days <= 20) {
            System.out.println("Leave request is approved by Director");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(days);
        }
    }
}