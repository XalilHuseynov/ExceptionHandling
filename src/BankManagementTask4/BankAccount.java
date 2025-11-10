package BankManagementTask4;

public class BankAccount {
    private int Id;
    private static int nextId;
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        nextId++;
        Id+=nextId;
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount<1){
            throw new BankException("Deposit failed. Amount can not be minus or zero");
        }else{
            System.out.println(amount+"$ added to "+owner+"'s balance...");
        }
    }

    public void withdraw(double amount){
        if(amount<1){
            throw new BankException("Withdraw failed. Amount can not be minus or zero");
        } else if (amount>balance) {
            throw new BankException("Withdraw failed. The amount exceeds your balance");
        }else{
            System.out.println("Withdraw is successful. ("+amount+") $ have been deducted from "+owner+"'s balance");
            balance-=amount;
        }
    }

    public String getOwner() {
        return owner;
    }

    public void showInfo(){
        System.out.println("["+Id+"] | Owner : "+owner+" | Balance : "+balance);
    }



}

