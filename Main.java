package club.app;

import club.model.*;

public class Main {

    public static void freezeRequest(Membership member, int days) {
        if (member instanceof Freezable) {
            Freezable f = (Freezable) member;

            try {
                f.freeze(days);
                System.out.println(member.getName()
                    + ": frozen " + days + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(member.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(member.getName()
                + ": freezing not available for " + member.type());
        }
    }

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
            Membership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        freezeRequest(members[2], 20);
        freezeRequest(members[2], 15);
        freezeRequest(members[3], 30);
        freezeRequest(members[0], 10);

        // Summary
        double total = 0;

        for (Membership member : members) {
            total = total + member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}
