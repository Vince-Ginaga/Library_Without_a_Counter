package library;

public class Penalty {
    private int penaltyID;
    private double amount;
    private String reason;
    private String paymentStatus;
    private final double ratePerDay = 20.0;
    public Penalty() { this(1, 0.0, "Overdue book"); }
    public Penalty(int penaltyID, double amount, String reason) {
        if (penaltyID <= 0) throw new IllegalArgumentException("Invalid penalty ID.");
        validateAmount(amount);
        if (reason == null || reason.trim().isEmpty()) throw new IllegalArgumentException("Reason cannot be empty.");
        this.penaltyID=penaltyID; this.amount=amount; this.reason=reason; this.paymentStatus="Unpaid";
    }
    private void validateAmount(double value) {
        if (value < 0 || Double.isNaN(value) || Double.isInfinite(value))
            throw new IllegalArgumentException("Invalid penalty amount.");
    }
    public double calculate(int daysLate) {
        if (daysLate < 0) throw new IllegalArgumentException("Invalid number of overdue days.");
        return daysLate * ratePerDay;
    }
    public void calculatePenalty(double amount) { validateAmount(amount); this.amount=amount; }
    public void processPayment() {
        if (amount <= 0) throw new IllegalArgumentException("Invalid payment amount.");
        if ("Paid".equals(paymentStatus)) throw new IllegalArgumentException("Penalty is already paid.");
        paymentStatus="Paid";
    }
    public void updatePaymentStatus(String status) {
        if (!"Paid".equalsIgnoreCase(status) && !"Unpaid".equalsIgnoreCase(status))
            throw new IllegalArgumentException("Invalid payment status.");
        paymentStatus=status.substring(0,1).toUpperCase()+status.substring(1).toLowerCase();
    }
    public int getPenaltyID() { return penaltyID; }
    public double getAmount() { return amount; }
    public String getReason() { return reason; }
    public String getPaymentStatus() { return paymentStatus; }
}
