package BusReservation;

public class Bus {
    int BusNo;
    boolean ac;
    int capacity;

    public Bus(int busNo, boolean ac, int capacity) {
        BusNo = busNo;
        this.ac = ac;
        this.capacity = capacity;
    }

    public int getBusNo() {
        return BusNo;
    }

    public void setBusNo(int busNo) {
        BusNo = busNo;
    }

    public boolean isAc() {
        return ac;
    }

    public void setAc(boolean ac) {
        this.ac = ac;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public void displayBusInfo(){
        System.out.println("Bus No:" +  BusNo + " AC:" +  ac  + " TotalCapacity:"+ capacity);
    }
}
