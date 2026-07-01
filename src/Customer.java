import java.util.List;
import java.util.Scanner;

public class Customer {
    private String name;
    private int phone;
    private Account acc;
    public Customer(String name,int phone, Account acc){
        this.name=name;
        this.phone=phone;
        this.acc=acc;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public Account getAcc() {
        return acc;
    }

    public void setAcc(Account acc) {
        this.acc = acc;
    }

}
