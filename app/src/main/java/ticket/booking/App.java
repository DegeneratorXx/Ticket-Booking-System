package ticket.booking;

import ticket.booking.entities.User;
import ticket.booking.services.UserBookingService;
import ticket.booking.utils.UserServiceUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.UUID;

public class App {

    public static void main(String[] args) {
        System.out.println("Running Ticket Booking System");
        Scanner scanner= new Scanner(System.in);

        int option=0;
        UserBookingService userBookingService;

        try{
            userBookingService = new UserBookingService();
        }catch (IOException ex){
            System.out.println("There is something wrong");
            return;
        }
        while(option!=7){
            System.out.println("Choose options:---- ");
            System.out.println("1. Sign up");
            System.out.println("2. Login");
            System.out.println("3. Fetch Bookings");
            System.out.println("4. Search Trains");
            System.out.println("5. Book a seat ");
            System.out.println("6. Cancel my Booking");
            System.out.println("7. Exit The App");
            option= scanner.nextInt();
            switch (option){

                // signup
                case 1:
                    System.out.println("Enter the username to signup--");
                    String nameToSignUp=scanner.next();
                    System.out.println("Enter the password to signup--");
                    String passToSignUp=scanner.next();
                    User userToSignUp = new User(nameToSignUp,
                            passToSignUp,
                            UserServiceUtil.hashPassword(passToSignUp),
                            new ArrayList<>(), //empty list for tickets
                            UUID.randomUUID().toString());

                    userBookingService.signUp(userToSignUp);
                    break;

                case 2:
                    System.out.println("Enter the username to login--");
                    String nameToLogin=scanner.next();
                    System.out.println("Enter the password to login--");
                    String passToLogin=scanner.next();

                    User loginUser = new User();
                    loginUser.setName(nameToLogin);
                    loginUser.setPassword(passToLogin);
                    try{
                    UserBookingService loginService = new UserBookingService(loginUser);
                    if(loginService.loginUser()){
                        System.out.println("Login Successful");
                    }
                    else{
                        System.out.println("Login Failed");
                    }
                    }
                    catch (IOException ex){
                        System.out.println("Something went wrong , Exception : "+ ex);
                    }

                case 3:

                case 4:
                case 5:
                case 6:
                case 7:
            }
        }
    }
}
