package BusReservation;
import java.text.ParseException;
import java.util.*;
import java.text.SimpleDateFormat;
public class Booking {
    String passengerName;
    int busNo;
    Date date;
    Scanner sc=new Scanner(System.in);
   Booking(){

        getInput();
   }
   public void getInput()
   {
       System.out.println("Enter your name:");
       passengerName=sc.next();
       System.out.println("Enter bus no:");
       busNo=sc.nextInt();
       System.out.println("Enter date dd-mm-yyyy");
       String dateInput=sc.next();
       SimpleDateFormat dateFormat=new SimpleDateFormat(("dd-MM-yyyy"));

       try {
           date=dateFormat.parse(dateInput);
       } catch (ParseException e) {
           throw new RuntimeException(e);
       }

   }
   public boolean isflag(ArrayList<Booking>bookings, ArrayList<Bus>buses){
       int capacity=0;
       for(Bus bus:buses){
           if(bus.getBusNo()==busNo)
               capacity=bus.getCapacity();
       }
       int booked=0;
       for(Booking b:bookings){
           if(b.busNo==busNo && b.date.equals(date)){
               booked++;
           }
       }
//       System.out.println("booked"+booked);
       return booked<capacity?true:false;
   }

    @Override
    public String toString() {
        return "Booking{" +
                "passengerName='" + passengerName + '\'' +
                ", busNo=" + busNo +
                ", date=" + date +

                '}';
    }
}
