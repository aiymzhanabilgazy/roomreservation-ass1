import project1.Room;

public class Main {
    public static void main(String[] args) {
        Room room1 = new Room.Builder()
                .setRoomNumber(121)
                .setBeds(1)
                .setBathrooms(1)
                .setPricePerNight(20000)
                .setHasWiFi(false)
                .setHasTV(false)
                .build();

        Room room2  = new Room.Builder()
                .setRoomNumber(223)
                .setBeds(3)
                .setBathrooms(2)
                .setPricePerNight(68000)
                .setHasWiFi(true)
                .setHasTV(true)
                .build();


        Room room3 = new Room.Builder()
                .setRoomNumber(181)
                .setBeds(2)
                .setBathrooms(1)
                .setPricePerNight(42000)
                .setHasWiFi(true)
                .setHasTV(true)
                .build();
        System.out.println(room1);
        System.out.println(room2);
        System.out.println(room3);
    }
}