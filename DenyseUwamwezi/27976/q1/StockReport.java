package q1;

public final class StockReport extends Inventory {
    private java.util.Date reportDate;
    private String remarks;

    public StockReport(int id, java.util.Date c, java.util.Date u,
                       String w, String l, String p,
                       String cn, String cc,
                       String sn, String se, String sp,
                       String pn, double up, int sl,
                       int qty, int reorder,
                       java.util.Date pd, int pq, String ps,
                       java.util.Date sd, int sq, String cust,
                       int totalItems, double stockValue,
                       java.util.Date reportDate, String remarks) {

        super(id, c, u, w, l, p, cn, cc, sn, se, sp,
              pn, up, sl, qty, reorder, pd, pq, ps, sd, sq, cust,
              totalItems, stockValue);

        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public String generateReport(String studentId) {
        return "Report Date: " + reportDate +
               "\nTotal Items: " + getTotalItems() +
               "\nStock Value: " + getStockValue() +
               "\nRemarks: " + remarks +
               "\nStudent ID: " + studentId;
    }
}
