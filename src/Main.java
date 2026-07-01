import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        Bank b=new Bank();
        b.loadAccounts();
        while(true){
            System.out.println("::Bank Management System::");
            System.out.println("1.Enter 1 to create saving account");
            System.out.println("2.Enter 2 to create current account");
            System.out.println("3.Enter 3 to check account");
            System.out.println("4.Enter 4 to Search account");
            System.out.println("5.Enter 5 to Deposit account");
            System.out.println("6.Enter 6 to Withdraw account");
            System.out.println("0.Enter 0 to exit");
            System.out.println("Enter choice : ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    b.addSAccounts();
                    break;
                case 2:
                    b.addCAccounts();
                    break;
                case 3:
                    b.checkBalance();
                    break;
                case 4:
                    b.searchAccount();
                    break;
                case 5:
                    b.depositamt();
                    break;
                case 6:
                    b.withdrawamt();
                    break;
                case 0:
                    b.saveAccounts();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!!!");

                    break;
            }
        }
        }
    }
