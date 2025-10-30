class Valet implements HotelService {
    public void startService() {
        System.out.println("Valet service started.");
    }

    public void pickUpVehicle(String plateNumber) {
        System.out.println("Valet picking up vehicle with plate: " + plateNumber);
    }
}