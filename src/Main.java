
public class Main {

    public static void main(String[] args) {

        FileHandler fileHandler = new FileHandler();

        RoomManager roomManager = new RoomManager();

        BookingManager bookingManager =
                new BookingManager(roomManager, fileHandler);

        Menu menu = new Menu(roomManager, bookingManager);

        menu.start();
    }
}
