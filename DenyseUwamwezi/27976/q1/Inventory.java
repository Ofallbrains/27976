package q1;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, java.util.Date c, java.util.Date u,
                     String w, String l, String p,
                     String cn, String cc,
                     String sn, String se, String sp,
                     String pn, double up, int sl,
                     int qty, int reorder,
                     java.util.Date pd, int pq, String ps,
                     java.util.Date sd, int sq, String cust,
                     int totalItems, double stockValue) {

        super(id, c, u, w, l, p, cn, cc, sn, se, sp,
              pn, up, sl, qty, reorder, pd, pq, ps, sd, sq, cust);

        if (totalItems < 0 || stockValue < 0)
            throw new IllegalArgumentException("Totals cannot be negative");

        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }

    public int getTotalItems() { return totalItems; }
    public double getStockValue() { return stockValue; }
}

