import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    Scanner sc =new Scanner(System.in);
private ArrayList<Account> accounts= new ArrayList<>();
void addSAccounts(){
    System.out.println("Enter the account number : ");
    String accNo=sc.next();
    sc.nextLine();
    System.out.println("Enter the account holder name : ");
    String accName=sc.next();
    sc.nextLine();
    System.out.println("Enter the Balance : ");
    double balance=sc.nextDouble();
    SavingAcc sa=new SavingAcc(accNo,accName,balance,3);
    accounts.add(sa);
    System.out.println("Saving accounts added : ");
}
    void addCAccounts(){
        System.out.println("Enter the account number : ");
        String accNo=sc.next();
        sc.nextLine();
        System.out.println("Enter the account holder name : ");
        String accName=sc.next();
        sc.nextLine();
        System.out.println("Enter the Balance : ");
        double balance=sc.nextDouble();
        CurrentAcc ca=new CurrentAcc(accNo,accName,balance,4000);
        accounts.add(ca);
        System.out.println("Current accounts added : ");
    }
void checkBalance(){
    for(Account account:accounts){
        account.display();
        System.out.println("------------------------------");
    }
}
    Account searchAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        Account account=null;
//        boolean found = false;
        for (Account acc : accounts) {
            if (acc.getAcNo().equals(accNo)) {
                acc.display();
                account=acc;
//                found = true;
                break;
            }
        }
        return account;
    }
void depositamt(){
    Account acc=searchAccount();
    if(acc!=null){
        System.out.println("Enter the amount to be deposited: ");
        double amt=sc.nextDouble();
        acc.deposit(amt);
        System.out.println("Amount deposited!!");
    }
    else{
        System.out.println("account doesnt exist!!");
    }
}
void withdrawamt(){
    Account acc=searchAccount();
    if (acc!=null){
        System.out.println("Enter amount to be withdrawn :");
        double amt=sc.nextDouble();
        acc.withdraw(amt);
        System.out.println("Amount withdrawn!!");
    }
}
void saveAccounts(){
    try{
        FileWriter fw=new FileWriter("bankaccounts.txt");
        for(Account acc: accounts){
            fw.write(acc.getAcNo()+","+acc.getAcHolder()+","+acc.getBalance());
            fw.write("\n");
        }
        System.out.println("file saved!!");
        fw.close();
}catch(IOException e){
        System.out.println("Io exception!!");
    }
}
void loadAccounts(){
    try{
        BufferedReader bf=new BufferedReader(new FileReader("bankaccounts.txt"));
        String line;

        while((line=bf.readLine())!=null){
            String[] data=line.split(",");
            String accNo=data[0];
            String accName=data[1];
            double balance=Double.parseDouble(data[2]);
            Account acc=new Account(accNo,accName,balance);
            accounts.add(acc);

        }
        bf.close();

    }catch(IOException e){
        System.out.println("Cant load the file!!");
    }
}
}
