public class Account {
    private String acNo;
    private String acHolder;
    private double balance;
    Account(String acNo, String acHolder, double balance){
        this.acNo=acNo;
        this.acHolder=acHolder;
        this.balance=balance;
    }
    public void deposit(double amount){
        balance=balance+amount;
        System.out.println("Your current balance is :");
    }

    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }

    public void withdraw(double amount) {
                if(amount>getBalance()){
            System.out.println("Your amount exceeds balance!!!");
        }else{
            setBalance(getBalance()-amount);
            System.out.println("Amount withdrawn!!");
        }
    }
    public void display(){
        System.out.println("account details!!!");
    }

    public String getAcHolder() {
        return acHolder;
    }

    public void setAcHolder(String acHolder) {
        this.acHolder = acHolder;
    }

    public String getAcNo() {
        return acNo;
    }

    public void setAcNo(String acNo) {
        this.acNo = acNo;
    }
}

class SavingAcc extends Account{
    private double interest;
    SavingAcc(String acNo, String acHolder, double balance,double interest){
        super(acNo,acHolder,balance);
        this.interest=interest;
    }
    public void addInterest(){
        setBalance(getBalance()+(getBalance() * (interest / 100)));
        System.out.println("Your saving account balance : ");
    }

    @Override
    public void withdraw(double amount) {
        if(amount>getBalance()){
            System.out.println("Your amount exceeds balance!!!");
        }else{
            setBalance(getBalance()-amount);
            System.out.println("Amount withdrawn!!");
        }
    }
    @Override
    public void display(){
        System.out.println("Saving Account");
        System.out.println("Account Number: "+getAcNo());
        System.out.println("Account Holder: "+getAcHolder());
        System.out.println("Account balance : "+getBalance());

    }
}
class CurrentAcc extends Account{
    private double overDraftLimit;
    public CurrentAcc(String acNo, String acHolder, double balance,double overDraftLimit){
        super(acNo,acHolder,balance);
        this.overDraftLimit=overDraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if((getBalance()+overDraftLimit)>amount){
            setBalance(getBalance()-amount);
            System.out.println();
        }else{
            System.out.println("overDraft Limit exceeded");
        }
    }
    public double getOverdraftLimit() {
        return overDraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overDraftLimit = overDraftLimit;
    }
    @Override
    public void display(){
        System.out.println("Current Account");
        System.out.println("Account Number: "+getAcNo());
        System.out.println("Account Holder: "+getAcHolder());
        System.out.println("Account balance : "+getBalance());

    }
}
