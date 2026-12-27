// Name: Christine Agyeiwaa Opare | Student ID: 22461977 | Question: 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Boateng", "0559876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 500, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(6000, "1234"));
        System.out.println("Kojo withdraws more than balance: " + kojo.withdraw(600, "4321"));
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 50, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 50, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "2468"));
        System.out.println("Change PIN to invalid PIN: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN: " + ama.changePin("1234", "2468"));
        System.out.println("Use new PIN successfully: " + ama.withdraw(100, "2468"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1234");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone number caught: " + ex.getMessage());
        }

        try {
            new MoMoWallet("Invalid User", "0241234567", "12a4");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid PIN caught: " + ex.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kojo transactions: " + kojo.getTransactionCount());
    }
}
