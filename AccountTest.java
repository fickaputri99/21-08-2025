public class AccountTest {
    public static void main(String[] args) {
        SavingAccount account1 = new
    SavingAccount();
        account1.nama = "Ficka";
        account1.saldo = "1000.0";
        account1.bunga = 0.02;
        account1.cetak();
        account1.deposit(15000);
        account1.withdraw();
        account1.calkulateInterest();

        SavingAccount account2 = new
    SavingAccount();
        account2.nama = "Putri";
        account2.saldo = "1000.0";
        account2.bunga = 0.02;
        account2.cetak();
        account2.deposit(15000);
        account2.withdraw();
        account2.calkulateInterest();

    }
}