// Abstract class Loan
public abstract class Loan {
    // i) Data members
    private String loan_id;
    private String loan_type;
    private double amount;
    private String customer_name;
    
    // ii) Default no-arg constructor
    public Loan() {
        this.amount = 0.0;
    }
    
    // iii) Set methods for loan_id and cust_name
    public void setLoanId(String loan_id) {
        this.loan_id = loan_id;
    }
    
    public void setCustomerName(String customer_name) {
        this.customer_name = customer_name;
    }
    
    // iv) Get methods for loan_id and cust_name
    public String getLoanId() {
        return loan_id;
    }
    
    public String getCustomerName() {
        return customer_name;
    }
    
    // v) Method to set the value of loan amount
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    // vi) Method to return the value of loan amount
    public double getAmount() {
        return amount;
    }
    
    // vii) Abstract method to indicate loan type
    public abstract String getLoanType();
}

// Concrete subclass that extends Loan
class HomeLoan extends Loan {
    @Override
    public String getLoanType() {
        return "Home Loan";
    }
}

// Main class to test the implementation
class Main {
    public static void main(String[] args) {
        // Create a HomeLoan object
        HomeLoan homeLoan = new HomeLoan();
        
        // Set values using methods from Loan class
        homeLoan.setLoanId("HL001");
        homeLoan.setCustomerName("John Doe");
        homeLoan.setAmount(500000.0);
        
        // Display loan information
        System.out.println("=== Loan Information ===");
        System.out.println("Loan ID: " + homeLoan.getLoanId());
        System.out.println("Customer Name: " + homeLoan.getCustomerName());
        System.out.println("Loan Amount: $" + homeLoan.getAmount());
        System.out.println("Loan Type: " + homeLoan.getLoanType());
    }
}