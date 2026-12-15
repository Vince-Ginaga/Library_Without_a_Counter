package edu.library.features;

import edu.library.model.TransactionRecord;

import java.util.List;
import java.util.stream.Collectors;

/** History filtering and display rules for student borrowing records. */
public class BorrowBookHistory {
    public List<TransactionRecord> active(List<TransactionRecord> records) {
        return records.stream().filter(item -> item.getStatus().equals("Borrowed")
                || item.getStatus().equals("Pending Inspection")).collect(Collectors.toList());
    }
    public List<TransactionRecord> completed(List<TransactionRecord> records) {
        return records.stream().filter(item -> item.getStatus().equals("Returned")).collect(Collectors.toList());
    }
    public List<TransactionRecord> overdue(List<TransactionRecord> records) {
        return records.stream().filter(item -> item.getOverdueFee() > 0).collect(Collectors.toList());
    }
    public long countActive(List<TransactionRecord> records) { return active(records).size(); }
    public long countCompleted(List<TransactionRecord> records) { return completed(records).size(); }
    public double unpaidTotal(List<TransactionRecord> records) {
        return records.stream().filter(TransactionRecord::isPaymentRequired)
                .filter(item -> !item.isPaid()).mapToDouble(TransactionRecord::getAmountDue).sum();
    }
    public boolean belongsToStudent(TransactionRecord record, int studentId) {
        return record != null && record.getUser().getUserId() == studentId;
    }
    public String statusLabel(TransactionRecord record) {
        return record == null ? "Unknown" : record.getStatus();
    }
    public String conditionLabel(TransactionRecord record) {
        return record == null ? "Not checked" : record.getCondition();
    }
    public boolean hasOutstandingFee(TransactionRecord record) {
        return record != null && record.isPaymentRequired() && !record.isPaid();
    }
    public String paymentLabel(TransactionRecord record) {
        if (record == null || !record.isPaymentRequired()) return "No fee";
        return record.isPaid() ? "Paid" : "Pending";
    }
}
