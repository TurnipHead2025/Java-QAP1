//Sheri Evangelene
//May 16-23 2026
//QAP1


public class Account {
    private String id;
    private String name;
    private int balance = 0;


 // constructors
    public Account(String id, String name){
        this.id = id;
        this.name = name;
    }

    public Account(String id, String name, int balance){
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

//methods
    public String getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public int getBalance(){
        return this.balance;
    }

    // deposit
    public int credit(int amount){
        this.balance = amount + balance;
        return balance;
    }
                        // withdrawl
    public int debit(int amount){
        if (amount <= balance){
            balance = balance- amount;
        }else{
            System.out.println("Amount exceeded balance");
        }
        return balance;
    }

    public int transferTo(Account other, int amount){
        if (amount <= balance){
            balance = balance - amount;
            other.credit(amount);
            }else{
                System.out.println("Amount exceeded balance");
            }
            return balance;
    }

    public String toString(){
        return "Account[id=" + id + ", name= " + name + ", balance=" + balance +"]";
    }


}
