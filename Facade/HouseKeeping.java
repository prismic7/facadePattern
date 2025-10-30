class HouseKeeping implements HotelService {
    public void startService() {
        System.out.println("Housekeeping service started.");
    }

    public void cleanRoom(String roomNumber) {
        System.out.println("Cleaning room number: " + roomNumber);
    }
}