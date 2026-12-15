package edu.library.features;

import edu.library.model.TransactionRecord;

/** Fee computation and payment-state helpers for returned books. */
public class Penalty {
    public static final double OVERDUE_FEE = 20.0;
    public static final double DAMAGE_FEE = 50.0;
    public double calculateOverdue(boolean overdue) { return overdue ? OVERDUE_FEE : 0.0; }
    public double calculateDamage(boolean damaged) { return damaged ? DAMAGE_FEE : 0.0; }
    public double calculateTotal(boolean overdue, boolean damaged) {
        return calculateOverdue(overdue) + calculateDamage(damaged);
    }
    public String describe(boolean overdue, boolean damaged) {
        if (!overdue && !damaged) return "No penalty.";
        if (overdue && damaged) return "₱70.00 total: overdue and damaged book.";
        return overdue ? "₱20.00 overdue fee." : "₱50.00 damaged book fee.";
    }
    public boolean isPaymentPending(TransactionRecord record) {
        return record != null && record.isPaymentRequired() && !record.isPaid();
    }
    public boolean isPaymentComplete(TransactionRecord record) {
        return record != null && record.isPaid();
    }
    public double amountDue(TransactionRecord record) {
        return record == null ? 0.0 : record.getAmountDue();
    }
    public String paymentStatus(TransactionRecord record) {
        if (record == null || !record.isPaymentRequired()) return "No fee";
        return record.isPaid() ? "Paid" : "Pending";
    }
    public String currency(double amount) { return String.format(java.util.Locale.US, "₱%.2f", amount); }
    public boolean validAmount(double amount) { return amount >= 0.0; }

    public double calculate(boolean overdue, boolean damaged, boolean alreadyPaid) {
        return alreadyPaid ? 0.0 : calculateTotal(overdue, damaged);
    }
    public String amountDescription(double amount) {
        return currency(amount) + (amount > 0 ? " due" : "");
    }
    public boolean isFeeFree(boolean overdue, boolean damaged) {
        return !overdue && !damaged;
    }
    public String overdueReason() { return "Book returned after its due date."; }
    public String damageReason() { return "Book returned with damage."; }
    public String paymentActionLabel() { return "Record Payment"; }
}
