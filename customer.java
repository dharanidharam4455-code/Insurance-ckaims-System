class Customer {

    private int customerId;
    private String name;
    private int policyNumber;
    private String policyName;

    public Customer(int customerId, String name, int policyNumber) {

        this.customerId = customerId;
        this.name = name;
        this.policyNumber = policyNumber;

        switch (policyNumber) {
            case 1:
                policyName = "Car Insurance";
                break;

            case 2:
                policyName = "Bike Insurance";
                break;

            case 3:
                policyName = "Health Insurance";
                break;

            case 4:
                policyName = "Home Insurance";
                break;

            default:
                policyName = "Invalid Policy";
        }
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public int getPolicyNumber() {
        return policyNumber;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void displayCustomer() {
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Customer Name : " + name);
        System.out.println("Policy Number : " + policyNumber);
        System.out.println("Policy Name   : " + policyName);
    }
}