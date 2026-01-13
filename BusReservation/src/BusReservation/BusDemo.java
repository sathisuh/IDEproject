package BusReservation;
import java.util.Scanner;
import java.util.ArrayList;

public class BusDemo {
    public static void main(String[] args) {
        ArrayList<Bus> buses=new ArrayList();
        ArrayList<Booking> bookings =new ArrayList();
        buses.add(new Bus(1,true,45));
        buses.add(new Bus(2,false,60));
        buses.add(new Bus(3,true,1));

        int userOpt=1;
        Scanner sc=new Scanner(System.in);
        for(Bus b:buses){
            b.displayBusInfo();
        }
        while(userOpt==1) {

              System.out.println("Enter 1 to bookings and 2 to exit");
               userOpt=sc.nextInt();

               for(Booking booking:bookings)
               {
                   System.out.println(booking.toString());
               }
            if(userOpt==1){
//                System.out.println("Booking...");
                Booking books=new Booking();
                if(books.isflag(bookings,buses)){
                    bookings.add(books);
                    System.out.println("Your booking is Successful");
                }
                else System.out.println("Sorry,Bus is full.Try another bus date");
            }
        }
    }
}
