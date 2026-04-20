public class NonSubscriberPassenger extends Passenger{
    private boolean discountCoupon;

    public NonSubscriberPassenger() {
        super();
    }

    public NonSubscriberPassenger(String name, String ID, boolean discountCoupon) {
        super(name, ID);
        this.discountCoupon = discountCoupon;
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }

    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    @Override
    public void reserveCar(Car car) throws Exception{
        if (car.getMaximumCapacity() == 0) {
            throw new Exception("the maximum capacity of the car equals zero");
        }
        setReservedCar(car);
        if (discountCoupon) {
            setTripCost(car.getFixedRoute().getTripPrice() - (car.getFixedRoute().getTripPrice() * 0.1));
        } else {
            setTripCost(car.getFixedRoute().getTripPrice());
        }
        car.setMaximumCapacity(car.getMaximumCapacity() -1);
    }

    @Override
    public String toString() {
        if (getReservedCar() == null){
            return "Name: " + getName() + " has no reservation";
        }
        if (discountCoupon) {
            return "Passenger Name: " + getName()
                    +"\nPassenger ID: " + getID()
                    +"\nReserved Car Code: " + getReservedCar().getCode()
                    +"\nPickup Address: " + getReservedCar().getFixedRoute().getPickupAddress()
                    +"\nDestination Address: " + getReservedCar().getFixedRoute().getDestinationAddress()
                    +"\nTrip Cost: " + getReservedCar().getFixedRoute().getTripPrice()
                    +"\nTrip Cost After Discount: " + getTripCost();
        }
        return "Passenger Name: " + getName()
                +"\nPassenger ID: " + getID()
                +"\nReserved Car Code: " + getReservedCar().getCode()
                +"\nPickup Address: " + getReservedCar().getFixedRoute().getPickupAddress()
                +"\nDestination Address: " + getReservedCar().getFixedRoute().getDestinationAddress()
                +"\nTrip Cost: " + getReservedCar().getFixedRoute().getTripPrice();
    }
}
