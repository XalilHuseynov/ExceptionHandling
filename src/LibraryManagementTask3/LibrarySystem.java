package LibraryManagementTask3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LibrarySystem {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library library = new Library(3,3);
        showMenu();
        int operation;
        do{
            operation = validateOperation(input);
            callOperations(operation,library,input);
        }while(operation!=0);
        System.out.println("\nLibrary management program ended...");


    }

    private static void callOperations(int operation, Library library,Scanner input) {
        switch (operation){
            case 1:
                try {
                    System.out.println("\nEnter information for add book");
                    System.out.print("Row : ");
                    int row = input.nextInt();
                    System.out.print("Column  : ");
                    int col = input.nextInt();
                    input.nextLine();
                    System.out.print("Title : ");
                    String title = input.nextLine();
                    System.out.print("Author : ");
                    String author = input.nextLine();
                    System.out.print("Enter year " );
                    int year = input.nextInt();
                    System.out.print("Enter price : ");
                    double price = input.nextDouble();
                    Book newBook = new Book(title,author,year,price);
                    library.addBook(row,col,newBook);
                }catch (IndexOutOfBoundsException e){
                    System.out.println(RED+"Index out of range. Error caught"+RESET);
                }catch (LibraryException e){
                    System.out.println(RED+e.getMessage()+RESET);
                }catch (InputMismatchException e){
                    System.out.println(RED+"You entered the wrong variable type! ! !"+RESET);
                }catch (Exception e){
                    System.out.println(RED+"General exception  : "+e.getMessage()+RESET);
                }
                break;
            case 2:
                System.out.println("\nEnter information dor update book");
                try {
                    System.out.print("Row : ");
                    int rowU = input.nextInt();
                    System.out.print("Column  : ");
                    int colU = input.nextInt();
                    input.nextLine();
                    System.out.print("Title : ");
                    String titleU = input.nextLine();
                    System.out.print("Author : ");
                    String authorU = input.nextLine();
                    System.out.print("Enter year " );
                    int yearU = input.nextInt();
                    System.out.print("Enter price : ");
                    double priceU = input.nextDouble();
                    library.updateBook(rowU,colU,titleU,authorU,yearU,priceU);
                }catch (IndexOutOfBoundsException e){
                    System.out.println(RED+"Index out of range. Error caught"+RESET);
                }catch (LibraryException e){
                    System.out.println(RED+e.getMessage()+RESET);
                }catch (InputMismatchException e){
                    System.out.println(RED+"You entered wrong variable type ! ! !"+RESET);
                }catch (Exception e){
                    System.out.println(RED+"General exception : "+e.getMessage()+RESET);
                }
                break;
            case 3:
                System.out.println("\nEnter information dor delete book");
                try {
                    System.out.print("Row : ");
                    int rowD = input.nextInt();
                    System.out.print("Column  : ");
                    int colD = input.nextInt();
                    library.deleteBook(rowD,colD);
                }catch (IndexOutOfBoundsException e){
                    System.out.println(RED+"Index out of range. Error caught "+RESET);
                }catch (LibraryException e){
                    System.out.println(RED+e.getMessage()+RESET);
                }catch (Exception e){
                    System.out.println(RED+"General exception : "+e.getMessage()+RESET);
                }
                break;
            case 4:
                library.viewBooks();
                break;
            case 5:
                showMenu();
                break;
            case 6:
                System.out.print("\nEnter title to search : ");
                input.nextLine();
                String titleSearch = input.nextLine();
                library.searchByTitle(titleSearch);
        }
    }


    public static void showMenu(){
        System.out.println("0 - exit");
        System.out.println("1 - add book");
        System.out.println("2 - update book");
        System.out.println("3 - delete book");
        System.out.println("4 - view books");
        System.out.println("5 - show menu");
        System.out.println("6 - search by title\n");
    }

    private static int validateOperation(Scanner input) {
        System.out.print("Enter operation : ");
        try {
            input.nextLine();
            int operation  = input.nextInt();
            while(operation!=1 && operation!=2 && operation!=3 && operation!=4 && operation!=5 && operation!=0 && operation!=6){
                System.out.print("Invalid selection. Try again(5 - to show menu) : ");
                operation= input.nextInt();
            }
            return operation;
        }catch (Exception e){
            System.out.println(RED+"You have to enter (int) type... Exception Handled"+RESET);
        }
        return -1;
    }



    }