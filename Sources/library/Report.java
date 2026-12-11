package library;

import java.time.LocalDate;

public class Report {
    private int reportID;
    private String reportType;
    private LocalDate dateGenerated;
    private String reportContent;
    public Report(int reportID, String reportType, String reportContent) {
        if (reportID <= 0) throw new IllegalArgumentException("Invalid report ID.");
        validateText(reportType, "Report type"); validateText(reportContent, "Report content");
        this.reportID=reportID; this.reportType=reportType; this.reportContent=reportContent;
        this.dateGenerated=LocalDate.now();
    }
    private void validateText(String value, String field) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(field + " cannot be empty.");
    }
    public void setReportType(String type) { validateText(type,"Report type"); reportType=type; }
    public void setReportContent(String content) { validateText(content,"Report content"); reportContent=content; }
    public void generateReport(String content) { setReportContent(content); dateGenerated=LocalDate.now(); }
    public int getReportID() { return reportID; }
    public String getReportType() { return reportType; }
    public LocalDate getDateGenerated() { return dateGenerated; }
    public String getReportContent() { return reportContent; }
}
