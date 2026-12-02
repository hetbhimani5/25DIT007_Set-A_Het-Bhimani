package club.app;
import club.model.BasicMembership;
import club.model.PremiumMembership;
import club.model.Membership;
import club.model.Freezable;
import club.model.FreezeLimitException;

public class Main {

    public static void main(String[] args) {

        
        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);

        } catch (RuntimeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] requestedNames = {
            "Meera", "Meera", "Karan", "Asha"
        };

        int[] requestedDays = {
            20, 15, 30, 10
        };

        for (int i = 0; i < requestedNames.length; i++) {

            for (Membership member : members) {

                if (member.getName().equals(requestedNames[i])) {

                    if (member instanceof Freezable) {

                        Freezable freezable = (Freezable) member;

                        try {
                            freezable.freeze(requestedDays[i]);

                            System.out.println(
                                member.getName()
                                + ": frozen "
                                + requestedDays[i]
                                + " day(s)"
                            );

                        } catch (FreezeLimitException e) {

                            System.out.println(
                                member.getName() + ": "
                                + e.getMessage()
                            );
                        }

                    } else {

                        System.out.println(
                            member.getName()
                            + ": freezing not available for "
                            + member.type()
                        );
                    }

                    break;
                }
            }
        }

        // Step 4: Summary
        double total = 0;

        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.printf(
            "Total fees: Rs. %.2f%n", total
        );
    }
}