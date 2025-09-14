package project1;

public class Room {
    private final int roomNumber;
    private final int beds;
    private final int bathrooms;
    private final int pricePerNight;
    private final boolean hasWiFi;
    private final boolean hasTV;

/// private constructor
    private Room(Builder builder) {
        this.roomNumber = builder.roomNumber;
        this.beds = builder.beds;
        this.bathrooms = builder.bathrooms;
        this.pricePerNight = builder.pricePerNight;
        this.hasWiFi = builder.hasWiFi;
        this.hasTV = builder.hasTV;
    }

    /// Builder class
    public static class Builder {
        private int roomNumber;
        private int beds;
        private int bathrooms;
        private int pricePerNight;
        private boolean hasWiFi;
        private boolean hasTV;

        public Builder setRoomNumber(int roomNumber) {
            this.roomNumber = roomNumber;
            return this;
        }
        public Builder setBeds(int beds) {
            this.beds = beds;
            return this;
        }
        public Builder setBathrooms(int bathrooms) {
            this.bathrooms = bathrooms;
            return this;
        }
        public Builder setPricePerNight(int pricePerNight) {
            this.pricePerNight = pricePerNight;
            return this;
        }
        public Builder setHasWiFi(boolean hasWiFi) {
            this.hasWiFi = hasWiFi;
            return this;
        }
        public Builder setHasTV(boolean hasTV) {
            this.hasTV = hasTV;
            return this;
        }
        public Room build() {
            return new Room(this);
        }


    }

    @Override
    public String toString() {
        return "Hotel Room Details: \n" +
                "Room Number:" + roomNumber + "\n" +
                "Beds:" + beds + "\n" +
                "Bathrooms:" + bathrooms +"\n"+
                "Price per Night:" + pricePerNight + "\n" +
                "WI-FI:" + (hasWiFi ? "Yes" : "No")+ "\n" +
                "TV:" + (hasTV ? "Yes" : "No") + "\n";
    }
}
