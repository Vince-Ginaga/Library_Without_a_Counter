package edu.library.features;

import edu.library.model.TransactionRecord;

/** Student return requests and librarian inspection decisions. */
public class ReturnBook {
    public boolean canRequestReturn(TransactionRecord record) {
        return record != null && "Borrowed".equals(record.getStatus());
    }
    public boolean isAwaitingInspection(TransactionRecord record) {
        return record != null && "Pending Inspection".equals(record.getStatus());
    }
    public boolean isCompleted(TransactionRecord record) {
        return record != null && "Returned".equals(record.getStatus());
    }
    public String requestMessage() {
        return "Return request sent. Please wait for librarian inspection.";
    }
    public String inspectionRequiredMessage() { return "The book must be inspected by a librarian."; }
    public String goodConditionMessage() { return "Return completed. Copy is available again."; }
    public String damagedConditionMessage() { return "Return completed. Book marked as damaged."; }
    public String condition(boolean damaged) { return damaged ? "Damaged" : "Good"; }
    public double feeForCondition(boolean damaged) { return damaged ? Penalty.DAMAGE_FEE : 0.0; }
    public boolean shouldRestoreAvailableCopy(boolean damaged) { return !damaged; }
    public boolean shouldIncreaseDamagedCount(boolean damaged) { return damaged; }

    public boolean shouldChargeOverdue(double fee) { return fee > 0.0; }
    public String inspectionStatus() { return "Pending Inspection"; }
    public String completedStatus() { return "Returned"; }
    public String borrowedStatus() { return "Borrowed"; }
    public boolean isValidDecision(String decision) {
        return "Good".equalsIgnoreCase(decision) || "Damaged".equalsIgnoreCase(decision);
    }
    public boolean isDamagedDecision(String decision) {
        return decision != null && decision.equalsIgnoreCase("Damaged");
    }

    public String feeSummary(boolean overdue, boolean damaged) {
        double total = (overdue ? Penalty.OVERDUE_FEE : 0.0)
                + (damaged ? Penalty.DAMAGE_FEE : 0.0);
        return String.format(java.util.Locale.US, "₱%.2f", total);
    }
    public boolean requiresLibrarianAction(TransactionRecord record) {
        return isAwaitingInspection(record);
    }
    public String returnRequestPath() { return "/return"; }
}
