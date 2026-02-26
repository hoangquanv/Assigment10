package O_Room;

import java.util.Scanner;

public class BedRoom extends Room {

    private int numberOfBeds;
    private Scanner scanner = new Scanner(System.in);

    public BedRoom() {
    }

    public BedRoom(String id, String name, double baseCost, int numberOfBeds) {
        super(id, name, baseCost);
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    @Override
    public void addRoom() {
        super.addRoom();
        System.out.print("Number Of Beds: ");
        setNumberOfBeds(scanner.nextInt());
    }

    @Override
    public void updateRoom() {
        super.updateRoom();
        System.out.print("Number Of Beds: ");
        setNumberOfBeds(scanner.nextInt());
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number Of Beds: " + numberOfBeds);
    }
}
