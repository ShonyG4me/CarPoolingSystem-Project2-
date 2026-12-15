import java.util.Random;

public class NonSubscriber extends Passenger {

    private boolean coupon;

    //con
    public NonSubscriber() {

    }

    public NonSubscriber(boolean coupon) {
        this.coupon = coupon;
    }

    public NonSubscriber(String name, String ID, double cost, Car car, boolean coupon) {
        super(name, ID, cost, car);
        this.coupon = coupon;
    }

    //getter & sitter coupon //***
    public boolean isCoupon() {
        return coupon;
    }

    public void setCoupon(boolean coupon) {
        this.coupon = coupon;
    }

    //override reserveCar method  //***
    public void reserveCar(Car car) throws Exception {
        if (car.getMaxCapacity() == 0) {
            throw new Exception("No cars available now..");
        }
        setCar(car);
        comuteCost();
    }

    //override comuteCost method  //***
    public void comuteCost() {

        double routePrice = getCar().getRoute().getPrice();
        if (coupon) {
            setCost(routePrice - (routePrice * 0.1));
        } else {
            setCost(routePrice);
        }
    }

    //override display  //***
    public void display() {
        System.out.println(" ");
        super.display();
        if (coupon) {
            System.out.println("Cost after 10% discount is " + getCost());
        }
    }
}
