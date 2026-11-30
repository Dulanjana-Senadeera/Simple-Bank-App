/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author HP
 */
public class Main {
    public static void main(String[] args) {
        Account account1=new Account("Jeffrey","Ting",1,2000);
        System.out.println("Account 1 created for:"+account1.getFirstName()+" "+account1.getLastName()+",Account Number:"+account1.getAccountNum()+",Initial Balance:"+account1.getBalance());

        Account account2=new Account("Hiran", "Patel",2,1000);
        System.out.println("Account 2 created for:"+account2.getFirstName()+" "+ account2.getLastName()+",Account Number:"+account2.getAccountNum()+",Initial Balance:"+ account2.getBalance());

        System.out.println("Account 1 balance:"+account1.getBalance());

        System.out.println("Account 2 balance:"+account2.getBalance());

        account1.deposit(250) ;

        System.out.println("Account 1 balance after deposit:"+account1.getBalance());

        account2.withdraw(500) ;

        System.out.println("Account 2 balance after withdrawal:"+account2.getBalance());

        Transaction t=new Transaction();

        t.transfer(account1,account2,250);

        System.out.println("Account 1 balance after transfer:"+account1.getBalance());

        System.out.println("Account 2 balance after transfer:"+account2.getBalance());
    }
}
    

