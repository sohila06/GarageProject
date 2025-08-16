package garage;
//class for handling payment
public class Payment {
    private double amount;     // payment amount
    private boolean isPaid;    // payment status
    // constructor to set the amount as unpaid
    public Payment(double amount) {
        this.amount = amount;
        this.isPaid = false; 
    }

    public void pay() {  // do the payment
        if (!isPaid) {
            isPaid = true;
            System.out.println("Payment of $" + amount + " completed successfully.");
        } else {
            System.out.println("Payment has already been made.");
        }
    }
    //check if payment is done
    public boolean isPaid() {
        return isPaid;
    }
    // get the amount
    public double getAmount() {
        return amount;
    }
}

