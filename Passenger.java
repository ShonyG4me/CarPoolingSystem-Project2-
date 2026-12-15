public abstract class Passenger {

    private String name;
    private String ID;
    private Car car;
    private double cost;

    //con
    public Passenger() {

    }

    public Passenger(String name, String ID, double cost, Car car) {
        this.name = name;
        this.ID = ID;
        this.cost = cost;
        this.car = car;
    }

    //getter & sitter Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //getter & sitter ID
    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    //getter & sitter Cost
    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    //getter & sitter car
    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    //reserveCar method -> 'add car to Passenger'
    public abstract void reserveCar(Car car) throws Exception; //exaption if car maxCapacity == 0 ?

    //comuteCost method -> 'comute cost of trip depend on type of passenger'
    public abstract void comuteCost();

    //display
    public void display() {
        System.out.println("Passenger Name: " + getName());
        System.out.println("Passenger ID: " + getID());
        System.out.println("Reserved Car: " + getCar().getCode());//do this to return car code not its refrence in memory
        System.out.println("Route price: " + getCar().getRoute().getPrice());
        System.out.println("The cost: " + getCost());
    }
}
