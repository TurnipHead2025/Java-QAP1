//Sheri Evangelene
//May 16-23 2026
//QAP1

public class TestAccount {
    public static void main(String args[]){
        
        Account acc1= new Account("NB101", "Nick Bostrom",5000 );
        Account acc2= new Account("DC101", "David Chalmers",4000 );

        System.out.println("Bostrom balance = " + acc1.getBalance());
        System.out.println("Chalmers balance = " + acc2.getBalance());

        acc1.transferTo(acc2,1000);

        System.out.println("Bostrom balance = " + acc1.getBalance());
        System.out.println("Chalmers balance = " + acc2.getBalance());


    }
}
