package BankManagementTask4;

import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank(6);
        int operation;
        showMenu();
        do{
            operation = validateOperation(input);
            callMethods(operation, bank,input);
        }while(operation!=0);
        System.out.println("Bank management program ended");
        

    }

    public static void callMethods(int operation, Bank bank, Scanner input){
        switch (operation){
            case 1:
                System.out.println("\nEnter information to add customer");
                try {
                    input.nextLine();
                    System.out.print("Add index : ");
                    int index= input.nextInt();
                    input.nextLine();
                    System.out.print("Set the name of customer : ");
                    String name = input.nextLine();
                    System.out.print("Set the balance for customer : ");
                    double balance = input.nextDouble();
                    BankAccount account =  new BankAccount(name,balance);
                    bank.addAccount(index,account);
                }catch (IndexOutOfBoundsException e){
                    System.out.println("Index out of range. Exception handled");
                }catch (BankException e){
                    System.out.println(e.getMessage());
                }catch (Exception e){
                    System.out.println("General exception : "+e.getMessage());
                }
                break;
            case 2:
                System.out.print("\nEnter index to delete account : ");
                try {
                    int index= input.nextInt();
                    bank.deleteAccount(index);
                }catch (IndexOutOfBoundsException e){
                    System.out.println("Index out of range. Exception handled");
                }catch (BankException e){
                    System.out.println(e.getMessage());
                }catch (Exception e){
                    System.out.println("General exception : "+e.getMessage());
                }
                break;
            case 3:
                System.out.println("\nEnter information to update account");
                try {
                    input.nextLine();
                    System.out.print("Add index : ");
                    int index = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter owner's name : ");
                    String owner = input.nextLine();
                    System.out.println("Enter default balance : ");
                    double balance = input.nextDouble();
                    BankAccount account = new BankAccount(owner,balance);
                    bank.updateAccount(index,account);
                }catch (IndexOutOfBoundsException e){
                    System.out.println("Index out of range. Exception handled");
                }catch (BankException e){
                    System.out.println(e.getMessage());
                }catch (Exception e){
                    System.out.println("General exception : "+e.getMessage());
                }
                break;
            case 4:
                bank.viewAccounts();
                break;
            case 5:
                showMenu();
                break;

        }
    }

    public static int validateOperation(Scanner input){
        System.out.print("\nEnter choice : ");
        try {
            input.nextLine();
            int operation= input.nextInt();

            while(operation!= 0 && operation!=1 && operation!=2 && operation!=3 && operation!=4 && operation!=5){
                System.out.print("Invalid choice. Select again (5-show menu) : ");
                operation=input.nextInt();
            }
            return operation;
        }catch (Exception e){
            System.out.println("Expected variable is (int). Exception handled");
            return -1;
        }
    }
    public static void showMenu(){
        System.out.println("\n0 - exit");
        System.out.println("1 - add account");
        System.out.println("2 - delete account");
        System.out.println("3 - update account");
        System.out.println("4 - show accounts");
        System.out.println("5 - show menu\n");
    }
}
