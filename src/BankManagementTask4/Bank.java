package BankManagementTask4;

public class Bank {
    BankAccount[] accounts;

    public Bank(int length) {
        accounts = new BankAccount[length];
    }

    public void viewAccounts(){
        for (int i = 0; i < accounts.length ; i++) {
            if(accounts[i]==null){
                System.out.print("[NULL]");
            }else{
                accounts[i].showInfo();
            }
            System.out.println();
        }
    }

    public void addAccount(int index,BankAccount account){
        if(accounts[index]==null){
            System.out.println(account.getOwner()+" is added to Bank");
            accounts[index]= account;
        }else{
            throw new BankException("Addition is not successful... accounts["+index+"] is not empty");
        }
    }

    public void deleteAccount(int index){
        if(accounts[index]==null){
            throw new BankException("Deletion is failed... accounts["+index+"] is already empty");
        }else{
            System.out.println(accounts[index].getOwner()+" is deleted from Bank");
            accounts[index]=null;
        }
    }

    public void updateAccount(int index,BankAccount account){
        if(accounts[index]!=null){
            accounts[index]=account;
        }else{
            throw new BankException("Update is failed... accounts["+index+"] is empty");
        }
    }

}
