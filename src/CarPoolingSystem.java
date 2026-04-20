import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarPoolingSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // requirement of the project 2
        Route route1 = new Route("Station-2", "Tuwaiq Academy", 40);
        Route route2 = new Route("Qassim", "Riyadh", 250);
        Route route3 = new Route("Jeddah", "Riyadh", 500);
        Route route4 = new Route("Station-3", "Station-2", 50);
        Route route5 = new Route("Station-1", "Mall", 70);


        List<Route> routeList = new ArrayList<>();
        routeList.add(route1);
        routeList.add(route2);
        routeList.add(route3);
        routeList.add(route4);
        routeList.add(route5);


        Car c1 = new Car("111", route1, 0);
        Car c2 = new Car("1245", route2, 20);

        Passenger p1 = new SubscriberPassenger("Abdullah", "1111");
        Passenger p2 = new NonSubscriberPassenger("Saud", "1112", true);

        try {
            p1.reserveCar(c1);

        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        try {
            p2.reserveCar(c2);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        List<Passenger> passengersList = new ArrayList<Passenger>();
        passengersList.add(p1);
        passengersList.add(p2);

        for (Passenger p : passengersList) {
            System.out.println(p);
            System.out.println("--------------------------");
        }

        System.out.println(c2.getMaximumCapacity());

        Car c3 = new Car("111 abc", route3, 15);
        Car c4 = new Car("1245 aaa", route4, 10);
        Car c5 = new Car("1 ffw", route5, 10);

        List<Car> carList = new ArrayList<>();
        carList.add(c1);
        carList.add(c2);
        carList.add(c3);
        carList.add(c4);
        carList.add(c5);




        // i added this if you are interested to see
        // i made a small navigation system for the user
        // the user can see many routes and choose where he want to go

//        System.out.println("               Welcome to Tuwaiq Car Pooling System");
//        int choice =0;
//        while (true){
//
//
//            System.out.println("How Can We Help You Today");
//            System.out.println("""
//                    1. Show Routes.
//                    2. Reserve Route.
//                    3. Show Reservations.
//                    4. Exit.\s""");
//            choice = input.nextInt();
//
//            if (choice == 4){
//                break;
//            }
//
//            switch (choice){
//                case 1:
//                    for (Route r : routeList){
//                        System.out.println("----------------------");
//                        System.out.println(r);
//                    }
//                    break;
//                case 2:
//                    input.nextLine();
//                    System.out.println("enter your name: ");
//                    String pName = input.nextLine();
//                    System.out.println("enter your ID: ");
//                    String Id = input.nextLine();
//
//                    System.out.println("are you subscriber? (1 for yes and 2 for no): ");
//                    int subOrNo = input.nextInt();
//
//                    int yesNoDiscount = 0;
//                    if (subOrNo == 2) {
//                        System.out.println("do you have discount coupon? (1 for yes and 2 for no): ");
//                        yesNoDiscount = input.nextInt();
//                    }
//                    Passenger p = null;
//                    if (subOrNo == 1){
//                        p = new SubscriberPassenger(pName, Id);
//                    } else if (subOrNo == 2 && yesNoDiscount == 1 ){
//
//                        p = new NonSubscriberPassenger(pName, Id, true);
//                    } else if (subOrNo == 2 && yesNoDiscount == 2){
//                        p = new NonSubscriberPassenger(pName, Id, false);
//                    }
//
//                    System.out.println("Select a trip by number:");
//                    // this loop is for showing the cars destination and seats left for the user to choose
//                    for (int i = 0; i < carList.size(); i++) {
//
//                        System.out.println((i + 1) + ". Destination: " + carList.get(i).getFixedRoute().getDestinationAddress()
//                                +". Available Seats: " + carList.get(i).getMaximumCapacity());
//                    }
//                    int routeChoice = input.nextInt();
//                    Route selectedRoute = routeList.get(routeChoice - 1);
//
//                    Car carAvailable = null;
//
//                    for (Car c: carList){
//                        //this loop to see if there is an available car for the user
//                        if (c.getFixedRoute().getDestinationAddress().equals(selectedRoute.getDestinationAddress())){
//                            carAvailable = c;
//                            break;
//                        }
//                    }
//                    //here if the user have choose the destination and if he found a car then
//                    // he will be assigned to it and successfully reserved but if there is no car then we will print sorry
//                    if (carAvailable !=null) {
//                        try {
//                            p.reserveCar(carAvailable);
//                        } catch (Exception e) {
//                            System.out.println(e.getMessage());;
//                        }
//                        if (p.getReservedCar() != null) {
//                            System.out.println(p);
//                            passengersList.add(p);
//                            System.out.println("Reservation Successful");
//                        }
//                    } else {
//                        System.out.println("sorry we couldn't find a car assigned to this route");
//                    }
//                    break;
//                case 3:
//                    for (Passenger passenger: passengersList){
//                        System.out.println(passenger);
//                        System.out.println("-----------------------------------------");
//                    }
//                    break;
//                default:
//                    System.out.println("shows from 1-4 only");
//                    break;
//            }
//
//        }

    }

}
