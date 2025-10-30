class FrontDesk {
    private Valet valet;
    private HouseKeeping houseKeeping;
    private Cart cart;

    public FrontDesk() {
        this.valet = new Valet();
        this.houseKeeping = new HouseKeeping();
        this.cart = new Cart();
    }

    public void requestValet(String plateNumber) {
        valet.startService();
        valet.pickUpVehicle(plateNumber);
    }

    public void requestCleaning(String roomNumber) {
        houseKeeping.startService();
        houseKeeping.cleanRoom(roomNumber);
    }

    public void requestCart(int numberOfCarts) {
        cart.startService();
        cart.requestCart(numberOfCarts);
    }
}