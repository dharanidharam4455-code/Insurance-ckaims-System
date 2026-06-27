import java.util.ArrayList;

class InsuranceClaimSystem {

    ArrayList<Claim> claims = new ArrayList<>();

    public void addClaim(Claim claim) {
        claims.add(claim);
        System.out.println("Claim Submitted Successfully.");
    }

    public void approveClaim(int claimId) {

        for (Claim c : claims) {
            if (c.getClaimId() == claimId) {
                c.approveClaim();
                System.out.println("Claim Approved Successfully.");
                return;
            }
        }

        System.out.println("Claim Not Found.");
    }

    public void rejectClaim(int claimId) {

        for (Claim c : claims) {
            if (c.getClaimId() == claimId) {
                c.rejectClaim();
                System.out.println("Claim Rejected.");
                return;
            }
        }

        System.out.println("Claim Not Found.");
    }

    public void displayAllClaims() {

        if (claims.isEmpty()) {
            System.out.println("No Claims Available.");
            return;
        }

        for (Claim c : claims) {
            c.displayClaim();
        }
    }
}