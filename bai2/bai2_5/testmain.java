package bai2.bai2_5;
public class testmain {
    public static void main(String[] args) {
        Customer c1 = new Customer(101, "Tan Ah Teck", 'm');
        System.out.println(c1);
        System.out.println("id is: " + c1.getId());
        System.out.println("name is: " + c1.getName());
        System.out.println("gender is: " + c1.getGender());
        Account a1 = new Account(888, c1, 88.88);
        System.out.println(a1);
        a1.setBalance(999.9);
        System.out.println("id is: " + a1.getId());
        System.out.println("customer is: " + a1.getCustomer());
        System.out.println("balance is: " + a1.getBalance());
        System.out.println("customer's name is: " + a1.getCustomerName());
        a1.deposit(50.0);
        System.out.println("balance after deposit: " + a1.getBalance());
        a1.withdraw(200.0);
        System.out.println("balance after withdraw: " + a1.getBalance());
        a1.withdraw(2000.0);
    }
}

