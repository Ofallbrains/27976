package q3;

public final class TaxRecord extends Payment {
    protected String receiptNo;
    protected double totalTax;

    public TaxRecord(int id, String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     double assessedTax, double paymentAmount,
                     String receiptNo)
            throws TaxDataException {
        super(id, authorityName, region, email, categoryName, rate, code,
              tin, taxpayerName, address, employerName, employerTIN, contact,
              employeeName, salary, employeeTIN,
              declarationMonth, totalIncome, assessedTax, paymentAmount);

        this.receiptNo = receiptNo;
    }

    public double computeTax() {
        totalTax = salary * rate;
        return totalTax;
    }

    public void printRecord() {
        System.out.println("Receipt: " + receiptNo + " | Total Tax: " + computeTax() + " 27976");
    }
}

