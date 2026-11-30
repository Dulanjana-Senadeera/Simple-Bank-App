/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author HP
 */
public class Account extends Customer{
    private int balance ;
    private int accountNumber ;

    public Account(String firstName,String lastName,int accountNumber,int balance){
        super(firstName,lastName);
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    public int getBalance(){
        return balance ;
    }
    public int getAccountNum(){
        return accountNumber ;
    }
    public void deposit(int amount) {
        if ( amount > 0 ) {
            this.balance+=amount;
            System.out.println("The deposit of "+amount+" is successful.The new balance is:"+this.balance);
        } else{
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(int amount){
        if (amount>0 && amount<=this.balance) {
            this.balance-=amount;
            System.out.println("Withdrawal of "+amount+" is successful.The new balance is:"+this.balance);
        } else if (amount<=0) {
            System.out.println("Invalid withdrawal amount.") ;
        } else{
            System.out.println("Insufficient balance for withdrawal.") ;
        }
    }
}
    
    

