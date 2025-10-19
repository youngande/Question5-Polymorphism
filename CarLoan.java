public class CarLoan extends Loan {
    // i) Define the variable car_lien
    private String car_lien;
    
    // ii) No-arg constructor
    public CarLoan() {
        super();
        setLoanId("");
        setCustomerName("");
    }
    
    // iii) Method to assign value to the lien
    public void setCarLien(String car_lien) {
        this.car_lien = car_lien;
    }
    
    // iv) Method to return the value of the lien
    public String getCarLien() {
        return car_lien;
    }
    
    @Override
    public String getLoanType() {
        return "Car Loan";
    }
}

// Main class to test CarLoan
class TestCarLoan {
    public static void main(String[] args) {
        // Create CarLoan object
        CarLoan carLoan = new CarLoan();
        
        // Set values using inherited methods from Loan
        carLoan.setLoanId("CL001");
        carLoan.setCustomerName("Alice Smith");
        carLoan.setAmount(25000.0);
        
        // Set car lien using CarLoan's method
        carLoan.setCarLien("Toyota Camry - VIN: 123456789");
        
        // Display information using get methods
        System.out.println("=== Car Loan Information ===");
        System.out.println("Loan ID: " + carLoan.getLoanId());
        System.out.println("Customer: " + carLoan.getCustomerName());
        System.out.println("Amount: $" + carLoan.getAmount());
        System.out.println("Loan Type: " + carLoan.getLoanType());
        System.out.println("Car Lien: " + carLoan.getCarLien()); // Using the lien get method
    }
}