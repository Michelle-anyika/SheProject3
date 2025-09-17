public class ATM {
    public void Deposit(int amount){
        System.out.println("deposited amount: "+ amount);
    }
    public void Deposit(String check, int amount){
        System.out.println("the check number "+ check +" deposited "+ amount);
    }
    public void deposit( int phoneNumber, int amount){
        System.out.println("deposited "+ amount +" via this phone "+ phoneNumber);
    }
}
