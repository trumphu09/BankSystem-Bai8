package bai8.src.main.java.banksystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println(" HE THONG NGAN HANG DANG KHOI DONG...");
        System.out.println("=========================================");
        
        BankAccount account = new BankAccount(5000000);
        System.out.println(" Khoi tao tai khoan thanh cong!");
        System.out.println(" So du hien tai: " + account.getBalance() + " VND");
        System.out.println("=========================================");
    }
}