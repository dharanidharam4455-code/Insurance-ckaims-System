class Claim {

    private int claimId;
    private Customer customer;
    private double claimAmount;
    private String status;

    public Claim(int claimId, Customer customer, double claimAmount) {
        this.claimId = claimId;
        this.customer = customer;
        this.claimAmount = claimAmount;
        this.status = "Pending";
    }

    public int getClaimId() {
        return claimId;
    }

    public void approveClaim() {
        status = "Approved";
    }

    public void rejectClaim() {
        status = "Rejected";
    }

    public void displayClaim() {

        System.out.println("\n------------------------------");
        System.out.println("Claim ID      : " + claimId);
        System.out.println("Customer Name : " + customer.getName());
        System.out.println("Customer ID   : " + customer.getCustomerId());
        System.out.println("Policy Number : " + customer.getPolicyNumber());
        System.out.println("Policy Type   : " + customer.getPolicyName());
        System.out.println("Claim Amount  : ₹" + claimAmount);
        System.out.println("Claim Status  : " + status);
        System.out.println("------------------------------");
    }
}