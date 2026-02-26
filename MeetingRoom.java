package O_Room;

import java.util.Scanner;

public class MeetingRoom extends Room {

    private int capacity;
    private Scanner sc = new Scanner(System.in);

    public MeetingRoom() {
    }

    public MeetingRoom(String id, String name, double baseCost, int capacity) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public void addRoom() {
        super.addRoom();
        System.out.print("Capacity: ");
        setCapacity(sc.nextInt());
        sc.nextLine(); // tránh lỗi buffer
    }

    @Override
    public void updateRoom() {
        super.updateRoom();
        System.out.print("Capacity: ");
        setCapacity(sc.nextInt());
        sc.nextLine(); // tránh lỗi buffer
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Capacity: " + capacity);
    }
}