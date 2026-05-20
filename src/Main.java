import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String email;
        do{
            System.out.println("Enter a proper email address: ");
            email = scanner.nextLine();
            if(email.isEmpty())
                System.out.println("No email address entered !!");
        }while(email.isEmpty());
        System.out.println(" the emaill address has been entered successfully !!");
        emailInserting( email);


    }public static void   emailInserting( String x) {
    {
        Scanner scanner = new Scanner(System.in);

         do{
             if(x.contains("@")) ;
             else
                 System.out.println("The email address is incorrect !!");

             }while(x.contains("@"));





    }


    }}
