public class Room {
        private int roomNumber;
        private String category;
        private double pricePerNight;

        public Room(int roomNumber, String category, double pricePerNight) {
            this.roomNumber = roomNumber;
            this.category = category;
            this.pricePerNight = pricePerNight;
        }

        public int getRoomNumber() {
            return roomNumber;
        }

        public String getCategory() {
            return category;
        }

        public double getPricePerNight() {
            return pricePerNight;
        }

        public void displayRoom() {
            System.out.println("Room Number: " + roomNumber);
            System.out.println("Category: " + category);
            System.out.println("Price per Night: Rs." + pricePerNight);
        }
    }


