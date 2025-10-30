class Cart implements HotelService {
    public void startService() {
        System.out.println("Cart service started.");
    }

    public void requestCart(int numberOfCarts) {
        System.out.println("Requesting " + numberOfCarts + " luggage cart(s).");
    }
}