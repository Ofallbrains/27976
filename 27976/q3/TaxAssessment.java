package q3;

import java.util.Date;

public class TaxAssessment extends TaxDeclaration {
    protected Date assessmentDate;
    protected double assessedTax;

    public TaxAssessment(int id, String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         double assessedTax)
            throws TaxDataException {
        super(id, authorityName, region, email, categoryName, rate, code,
              tin, taxpayerName, address, employerName, employerTIN, contact,
              employeeName, salary, employeeTIN,
              declarationMonth, totalIncome);

        if (assessedTax < 0) throw new TaxDataException("Tax must be >= 0");

        this.assessmentDate = new Date();
        this.assessedTax = assessedTax;
    }
}
