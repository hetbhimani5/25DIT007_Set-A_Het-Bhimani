package club.model;

public class PremiumMembership
        extends Membership implements Freezable {

    private int frozenDays;

    public PremiumMembership(String name) {
        super(name);
    }

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500.0;
    }

    // Override totalFee using super
    @Override
    public double totalFee() {

        double total = super.totalFee();

        if (getMonths() >= 6) {
            total = total - (total * 0.10);
        }

        return total;
    }

    // Freeze membership
    @Override
    public void freeze(int days) throws FreezeLimitException {

        int daysLeft = MAX_FREEZE_DAYS - frozenDays;

        if (days < 1 || days > daysLeft) {
            throw new FreezeLimitException(daysLeft);
        }

        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}