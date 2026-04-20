public class SubscriberPassenger extends Passenger{

    public SubscriberPassenger() {
    }

    public SubscriberPassenger(String name, String ID) {
        super(name, ID);
    }

    @Override
    public void reserveCar(Car car) throws Exception {
        if (car.getMaximumCapacity() == 0) {
            throw new Exception("the maximum capacity of the car equals zero");
        }
        setReservedCar(car);
        setTripCost(car.getFixedRoute().getTripPrice() * 0.50);
        car.setMaximumCapacity(car.getMaximumCapacity()-1);
    }

    @Override
    public String toString() {
        if (getReservedCar() == null){
            return "Name: " + getName() + " has no reservation";
        }
        return "Passenger Name: " + getName()
                +"\nPassenger ID: " + getID()
                +"\nReserved Car Code: " + getReservedCar().getCode()
                +"\nPickup Address: " + getReservedCar().getFixedRoute().getPickupAddress()
                +"\nDestination Address: " + getReservedCar().getFixedRoute().getDestinationAddress()
                +"\nTrip Cost: " + getReservedCar().getFixedRoute().getTripPrice()
                +"\nTrip Cost After Discount: " + getTripCost();
    }
}
