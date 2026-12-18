public class Penalty {

    // DAMAGE FEE
    private static double damageFee = 50.00;

    public static double getDamageFee() {
        return damageFee;
    }

    public static void setDamageFee(double newDamageFee) {
        if (Double.isNaN(newDamageFee)
                || Double.isInfinite(newDamageFee)
                || newDamageFee < 0) {
            throw new IllegalArgumentException(
                    "Damage fee must be a valid non-negative amount."
            );
        }

        damageFee = newDamageFee;
    }

    // CALCULATE OVERDUE PENALTY
    public static double calculatePenalty(User user, long daysLate) {
        return Math.max(0, daysLate) * user.getOverdueFeePerDay();
    }

    // CALCULATE DAMAGE FEE
    public static double calculateDamageFee(boolean damaged) {
        return damaged ? getDamageFee() : 0.00;
    }

    // CALCULATE TOTAL PENALTY
    public static double calculateTotalPenalty(
            User user, long daysLate, boolean damaged) {

        double overduePenalty = calculatePenalty(user, daysLate);
        double damagePenalty = calculateDamageFee(damaged);

        return overduePenalty + damagePenalty;
    }

    // DISPLAY PENALTY DETAILS
    public static void displayPenalty(
            User user, long daysLate, boolean damaged) {

        System.out.println("\n===== PENALTY DETAILS =====");
        System.out.println("Days Late: " + Math.max(0, daysLate));
        System.out.println("Penalty Per Day: PHP "
                + user.getOverdueFeePerDay());
        System.out.println("Overdue Penalty: PHP "
                + calculatePenalty(user, daysLate));
        System.out.println("Book Damaged: " + (damaged ? "Yes" : "No"));
        System.out.println("Damage Fee: PHP "
                + calculateDamageFee(damaged));
        System.out.println("Total Penalty: PHP "
                + calculateTotalPenalty(user, daysLate, damaged));
    }

    // SUPPORT EXISTING TWO-ARGUMENT CALLS
    public static void displayPenalty(User user, long daysLate) {
        displayPenalty(user, daysLate, false);
    }
}
