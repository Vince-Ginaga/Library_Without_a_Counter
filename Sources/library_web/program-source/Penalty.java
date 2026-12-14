public class Penalty {

    private static final double PENALTY_PER_DAY = 20.00;

    public static void calculatePenalty(int daysLate) {

        double totalPenalty = daysLate * PENALTY_PER_DAY;

        System.out.println("\n===== PENALTY DETAILS =====");
        System.out.println("Days Late: " + daysLate);
        System.out.println("Penalty Per Day: ₱" + PENALTY_PER_DAY);
        System.out.println("Total Penalty: ₱" + totalPenalty);

        if (daysLate == 0) {
            System.out.println("No penalty. Thank you for returning on time!");
        }
    }
}