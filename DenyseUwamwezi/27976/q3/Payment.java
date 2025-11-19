package q3;


import java.util.Date;

public class Payment extends TaxAssessment {
    protected Date paymentDate;
    protected double paymentAmount;

    public Payment(int id, String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   double assessedTax, double paymentAmount)
            throws TaxDataException {
        super(id, authorityName, region, email, categoryName, rate, code,
              tin, taxpayerName, address, employerName, employerTIN, contact,
              employeeName, salary, employeeTIN,
              declarationMonth, totalIncome, assessedTax);

        if (paymentAmount <= 0)
            throw new TaxDataException("Payment must be > 0");

        this.paymentDate = new Date();
        this.paymentAmount = paymentAmount;
    }
}

