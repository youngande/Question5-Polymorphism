public class CarLoanApplication {
    public static void main(String[] args) {
        // i) Create car loan objects
        CarLoan carLoan1 = new CarLoan();
        CarLoan carLoan2 = new CarLoan();
        CarLoan carLoan3 = new CarLoan();
        
        // ii) Assign values to their id, type, amount and name for carLoan1
        carLoan1.setLoanId("CL001");
        carLoan1.setCustomerName("John Kamau");
        carLoan1.setAmount(1500000.0);
        
        // iii) Assign value to the car_lien for carLoan1
        carLoan1.setCarLien("Toyota Land Cruiser - VIN: JTEHT05J042096753");
        
        // ii) Assign values to their id, type, amount and name for carLoan2
        carLoan2.setLoanId("CL002");
        carLoan2.setCustomerName("Mary Wanjiku");
        carLoan2.setAmount(800000.0);
        
        // iii) Assign value to the car_lien for carLoan2
        carLoan2.setCarLien("Subaru Forester - VIN: JF2SJABC5EH468192");
        
        // ii) Assign values to their id, type, amount and name for carLoan3
        carLoan3.setLoanId("CL003");
        carLoan3.setCustomerName("David Ochieng");
        carLoan3.setAmount(1200000.0);
        
        // iii) Assign value to the car_lien for carLoan3
        carLoan3.setCarLien("Mercedes Benz C200 - VIN: WDDWF4FB7CF794621");
        
        // Display all car loan information
        System.out.println("=== CAR LOAN MANAGEMENT SYSTEM ===");
        System.out.println("===================================");
        
        displayCarLoanInfo(carLoan1);
        displayCarLoanInfo(carLoan2);
        displayCarLoanInfo(carLoan3);
        
        // Display summary
        System.out.println("\n=== SUMMARY ===");
        System.out.println("Total Car Loans: 3");
        double totalAmount = carLoan1.getAmount() + carLoan2.getAmount() + carLoan3.getAmount();
        System.out.printf("Total Loan Amount: $%,.2f%n", totalAmount);
    }
    
    // Helper method to display car loan information
    public static void displayCarLoanInfo(CarLoan carLoan) {
        System.out.println("\n--- Car Loan Details ---");
        System.out.println("Loan ID: " + carLoan.getLoanId());
        System.out.println("Customer Name: " + carLoan.getCustomerName());
        System.out.printf("Loan Amount: $%,.2f%n", carLoan.getAmount());
        System.out.println("Loan Type: " + carLoan.getLoanType());
        System.out.println("Car Lien: " + carLoan.getCarLien());
        System.out.println("------------------------");
    }
}