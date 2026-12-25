
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHandler {

    private final String FILE_NAME = "bookings.txt";

    public void saveBookings(ArrayList<Booking> bookings) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Booking b : bookings) {

                String data =
                        b.getBookingId() + "|" +
                                b.getCustomerName() + "|" +
                                b.getRoomNumber() + "|" +
                                b.getCheckIn() + "|" +
                                b.getCheckOut() + "|" +
                                b.getTotalAmount() + "|" +
                                b.getStatus();

                writer.write(data);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public ArrayList<Booking> loadBookings() {

        ArrayList<Booking> bookings = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return bookings;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 7) {

                    Booking booking = new Booking(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            LocalDate.parse(data[3]),
                            LocalDate.parse(data[4]),
                            Double.parseDouble(data[5]),
                            data[6]
                    );

                    bookings.add(booking);
                }
            }

        } catch (IOException | RuntimeException e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        }

        return bookings;
    }
}
