package ClassTask1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter password : ");
        String password = input.nextLine();
        try {
            if(password.length()<6){
                throw new InvalidPasswordException("Password should be at least 6 simvols");
            }else{
                System.out.println("Password is taken");
            }
        }catch (InvalidPasswordException e){
            System.out.println(e.getMessage());
        }
    }
}
