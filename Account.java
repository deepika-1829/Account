package sample;
import java.util.ArrayList;

public class Customer {
	private int accountNumber;
	private String name;
	private int balance;
	private String accountType;
	private String email;
	ArrayList<Customer> list=new ArrayList<>();
	public Customer(int accountNumber,String name,int  balance,String accountType,String email) {
		this.accountNumber=accountNumber;
		this.name=name;
		this.balance=balance;
		this.accountType=accountType;
		this.email=email;
	}
	public int getAccountNumber() {
		return accountNumber; 
		}
    public void setAccountNumber(int accountNumber) 
    { 
    	this.accountNumber = accountNumber;
    	}
    public String getName() {
    	return name;
    }
    public void setName(String name) {
    	this.name=name;
    }
    public int getBalance() {
    	return balance;
    }
    public void  setBalance(int  balance) {
    	this.balance=balance;
    }
    public String getAccountType() {
    	return accountType;
    }
    public void setAccountType() {
    	this.accountType=accountType;
    }
    public String getEmail() {
    	return email;
    }
    public void setEmail(String email) {
    	this.email=email;
    }
    public boolean createAccount(Customer cust) {
        if(cust!=null){
            list.add(cust);
            return true;
        } 
        return false;
        
     }
     public boolean deposit(int accno,int amount){
         for(Customer c:list){
             if(c.getAccountNumber()==accno){
                 c.setBalance(c.getBalance()+amount);
                 return true;
             }
             
         }
         return  false;
     }


     public boolean withdraw(int accno,int amount){
         for(Customer c:list){
             if(c.getAccountNumber()==accno){
                 if(c.getBalance()>amount)
                    c.setBalance(c.getBalance()-amount);
                 return true;
             }

         }
         return  false;
     } 
     
     public void checkBalance(int accountNumber){
         for(Customer c:list){
             if(c.getAccountNumber()==accountNumber)
                System.out.println(c.getBalance());
             

         }
     }

     public boolean deposit(int accno1,int amount1,int accno2){
         int tramt=0;
         for(Customer c :list){
             if(c.getAccountNumber()==accno1){
                 tramt=c.getBalance();
                 c.setBalance(c.getBalance()-amount1);
               
             }
             if(c.getAccountNumber()==accno2){
                 c.setBalance(c.getBalance()+tramt);
                 return true;
             }

         }
         return  false;
     }
     
     public void searchCustomer(int accountNumber){
         for(Customer c:list){
             if(c.getAccountNumber()==accountNumber) {
                 System.out.println("Name: " + c.getName());
                 System.out.println("Balance: " + c.getBalance());
                 System.out.println("Account Type:" + c.getAccountType());
                 System.out.println("Email: " + c.getEmail());
             }
         }
     }


     public void displayCustomers(int accountNumber){
         for(Customer customer:list){
            System.out.println("Account number: "+customer.getAccountNumber());
             System.out.println("Name:"+ customer.getName());
             System.out.println("Balance: "+customer.getBalance());
             System.out.println("Account Type:"+customer.getAccountType());
             System.out.println("Email: "+customer.getEmail());
         }
     }
    

}
