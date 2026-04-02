public class Main {
    public static void main(String[] args) {
        Approver supervisor = new Supervisor();
        Approver manager = new Manager();
        Approver director = new Director();
        // create a chain here
        supervisor.nextApprover(manager);
        manager.nextApprover(director);
        // process a leave request here
        int leaveDays = 8;
        System.out.println(("Leave request is submitted for " + leaveDays + " days"));
        supervisor.processLeaveRequest(leaveDays);
    }
}
