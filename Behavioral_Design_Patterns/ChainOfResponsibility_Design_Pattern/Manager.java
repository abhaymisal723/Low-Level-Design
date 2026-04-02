public class Manager extends Approver {
    @Override
    public void processLeaveRequest(int days) {
        if (days <= 10) {
            System.out.println("Leave request is approved by Manager");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(days);
        }
    }
}