import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InsuranceClaimSystem system = new InsuranceClaimSystem();

        while (true) {

            System.out.println("\n========== INSURANCE CLAIM SYSTEM ==========");
            System.out.println("1. Submit Claim");
            System.out.println("2. Approve Claim");
            System.out.println("3. Reject Claim");
            System.out.println("4. View All Claims");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.println("\nAvailable Policies");
                    System.out.println("1. Car Insurance");
                    System.out.println("2. Bike Insurance");
                    System.out.println("3. Health Insurance");
                    System.out.println("4. Home Insurance");

                    System.out.print("Select Policy Number: ");
                    int policyNumber = sc.nextInt();

                    System.out.print("Enter Claim ID: ");
                    int claimId = sc.nextInt();

                    System.out.print("Enter Claim Amount: ");
                    double amount = sc.nextDouble();

                    Customer customer = new Customer(customerId, name, policyNumber);
                    Claim claim = new Claim(claimId, customer, amount);

                    system.addClaim(claim);
                    break;

                case 2:

                    System.out.print("Enter Claim ID: ");
                    system.approveClaim(sc.nextInt());
                    break;

                case 3:

                    System.out.print("Enter Claim ID: ");
                    system.rejectClaim(sc.nextInt());
                    break;

                case 4:

                    system.displayAllClaims();
                    break;

                case 5:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}