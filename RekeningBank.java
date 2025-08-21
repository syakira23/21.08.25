public class RekeningBank {

    public static void main(String args[]) {
        Customer customer1 = new Customer("Damien", 1000, 0.01);
        Customer customer2 = new Customer("Bill", 2000, 0.01);

        customer1.displayCustomer();
        customer2.displayCustomer();
    }
}

class Customer {
    public double balance;
    public double interestRate;
    public String name;

    public Customer(String name, double balance, double interestRate) {
        this.name = name;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    public void displayCustomer() {
        System.out.println("Customer: " + name + ", Balance: " + balance + ", Interest Rate: " + interestRate);
    }
}
