public class BankAccount {

    private long balance ;

    public synchronized void Depositor(long amount){
        balance += amount ;
    }
    //การถอนเงิน
    public  synchronized void Withdrawer(long amount){
        if(balance>=amount)
            balance -= amount ;
    }
    //เรียกใช้เงิน
    public long getBalance(){
        return this.balance ;
    }
}