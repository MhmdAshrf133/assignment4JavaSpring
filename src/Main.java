
import java.util.*;
public class Main {

    void initiateSeats (int rows, int columns , char[][] seats){
        for (int i=0; i<rows; i++) {
            for (int j=0; j<columns; j++) {
                seats[i][j] = 'O';
            }
        }
    }
    int mainMenu(){
        Scanner input = new Scanner(System.in);
        System.out.println("1. Display Seats \n" +
                "2. Book Seat \n" +
                "3. Cancel Booking \n" +
                "4. Show all movies. \n" +
                "5. Show number of available and booked seats \n" +
                "0. Exit");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();
        return choice;
    }

void displaySeats( char[][] seats){
        System.out.println("All Seats: ");
        for (int i=0; i<seats.length; i++) {
            for (int j=0; j<seats[i].length ; j++) {
                System.out.print((i+1)+""+(j+1)+":" +(seats[i][j]=='O'?"Available":"Booked")+"  ");
            }
            System.out.println();
        }
}


void bookSeat( char[][] seats){
        Scanner input = new Scanner(System.in);
        displaySeats(seats);

        do{
            System.out.println("Chose Seat: ");
            int seatChoice = input.nextInt();
            int rowNumber =seatChoice/10-1;
            int seatNumber =seatChoice%10-1;
            if (!isvalidChoice(seatChoice,seats)) {
                System.out.println("Please enter a valid choice");
                continue;
            }
            if (seats[rowNumber][seatNumber]=='O') {
                seats[rowNumber][seatNumber] = 'X' ;
                System.out.println("Seat Booked Successfully");
                break ;
            }
            else {
                System.out.println("booked seat ,chose another.");
            }
        }
        while(true) ;

        }
        boolean isvalidChoice(int choice , char[][] seats){
            int rowNumber =choice/10-1;
            int seatNumber =choice%10-1;
            return ((rowNumber>=0&&rowNumber<seats.length)&&(seatNumber>=0&&seatNumber<seats[0].length)) ;
        }

        void showAllMovies(String[] movies){
        System.out.println("All Movies: ");
        for (int i=0; i<movies.length; i++)
        {
            System.out.print(movies[i]+"  ");
        }
System.out.println();
        }

        void cancelBooking(char[][] seats){
        Scanner input = new Scanner(System.in);

        do{
            System.out.println("Enter seat number you want to cancel: ");
            int seatChoice = input.nextInt();
            int rowNumber =seatChoice/10-1;
            int seatNumber =seatChoice%10-1;

            if (!isvalidChoice(seatChoice,seats)) {
                System.out.println("Please enter a valid choice");
                continue;
            }
            if (seats[rowNumber][seatNumber]=='O') {
                System.out.println("it's not booked .");
                break ;
            }
            else {
                seats[rowNumber][seatNumber] = 'O' ;
                System.out.println("canceled Successfully");
                break ;
            }

        }while(true) ;




        }

        int numberOfAvailableSeats(char[][] seats){
        int counter = 0;
        for (int i=0; i<seats.length; i++) {
            for (int j=0; j<seats[i].length; j++) {
                if (seats[i][j]=='O') {
                    counter++;
                }
            }
        }
        return counter;
        }

        int  numberOfBookedSeats(char[][] seats){
        int counter = 0;
        for (int i=0; i<seats.length; i++) {
            for (int j=0; j<seats[i].length; j++) {
                if (seats[i][j]=='X') {
                    counter++;
                }
            }
        }
        return counter;
        }

        boolean isAlmostFull(char[][] seats){
        double numberOfAllSeats = numberOfAvailableSeats(seats)+numberOfBookedSeats(seats);
        double numberOfBookedSeats = numberOfBookedSeats(seats);
        return ((numberOfBookedSeats/numberOfAllSeats)*100>=80) ;
        }

    public  void main(String[] args) {
        Scanner input = new Scanner(System.in);
    System.out.println("Enter number of rows and columns : ");
        int rows =input.nextInt() , columns=input.nextInt();
        char[][] seats = new char [rows][columns]  ;
        initiateSeats(rows, columns, seats);
        String[] movieNames = {"Superman","Avatar","Minecraft","Inside Out","F1"};
        int  choice ;
        do{
            if(isAlmostFull(seats))
                System.out.println("Almost Full");
             choice = mainMenu();
            switch (choice){
                case 1->{
                  displaySeats(seats);
                }
                case 2->{
                   bookSeat(seats);
                }
                case 3->{
                    cancelBooking(seats);
                }
                case 4->{
                showAllMovies(movieNames);
                }
                case 5->{
                    System.out.println("Enter number of available seats: " +numberOfAvailableSeats(seats));
                    System.out.println("Enter seat number you want to book: "+numberOfBookedSeats(seats));
                } case 0 ->{
                    System.out.println("goodbye");
                    break ;
                }
            }

        } while(choice!=0) ;





    }
}
