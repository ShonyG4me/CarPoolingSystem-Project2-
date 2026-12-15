public class Subscriber extends Passenger {

    //con
    public Subscriber() {
    }

    public Subscriber(String name, String ID, double cost, Car car) {
        super(name, ID, cost, car);
    }

    //override reserveCar method  //***
    public void reserveCar(Car car) throws Exception {

        if (car.getMaxCapacity() == 0) {
            throw new Exception("No cars available now..");
        }
        setCar(car); //store it similar to this.car = car.. to make sure
        comuteCost();
    }


    //override comuteCost method  //***
    public void comuteCost() {

        double routePrice = getCar().getRoute().getPrice();
        setCost(routePrice * 0.5);
    }


    //override display  //***
    public void display() {
        System.out.println(" ");
        super.display();
        System.out.println("Cost after 50% discount is " + getCost());
    }
}
