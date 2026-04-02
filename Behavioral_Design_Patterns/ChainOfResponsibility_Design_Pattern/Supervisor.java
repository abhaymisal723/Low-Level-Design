public class Supervisor extends Approver {
    @Override
    public void processLeaveRequest(int days) {
        if (days <= 5) {
            System.out.println("Leave request is approved by Supervisor");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(days);
        }
    }
}