//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ATM a = new ATM();
        a.Deposit(10000);
        a.Deposit("CK234", 1000000);
        a.Deposit("0791220410",30000000);
    }
}