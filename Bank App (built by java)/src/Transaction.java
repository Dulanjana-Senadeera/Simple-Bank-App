/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author HP
 */
public class Transaction {
    public Transaction(){
    }
    public void transfer(Account acc1,Account acc2,int amount){
        if(amount>0 && acc1.getBalance()>=amount){
            acc1.withdraw(amount); 
            acc2.deposit(amount);
            System.out.println("Transfer of "+amount+" from account"+acc1.getAccountNum()+" to account"+acc2.getAccountNum()+" successful.");
        }else if(amount<=0){
            System.out.println("Invalid transfer amount.") ;
        }else{
            System.out.println("Insufficient balance in account "+acc1.getAccountNum()+"for transfer.");
        }
    }
}
    

