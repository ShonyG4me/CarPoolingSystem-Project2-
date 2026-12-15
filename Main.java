//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//***
        //Routes
        Route r1 = new Route("Al Wurud", "SAB", 60.0);
        Route r2 = new Route("National Museum", "GOSI", 45.0);
        //Cars
        Car c1 = new Car(r1, 4, "1773");
        Car c2 = new Car(r2, 0, "1005");
        //Passengers Array
        Passenger[] list = new Passenger[2];
        list[0] = new Subscriber("Sara", "1125555667", 0, null);
        list[1] = new NonSubscriber("Lolo", "1139987577", 0, null, false);
        //try-catch
        try {
            list[0].reserveCar(c1);
        } catch (Exception e) {
            System.out.println("Error for " + list[0].getName() + ": " + e.getMessage());
        }
        try {
            list[1].reserveCar(c2);
        } catch (Exception e) {
            System.out.println("Error for " + list[1].getName() + ": " + e.getMessage());
        }

        //Passengers Data 
        for (Passenger p : list) {
            if (p.getCar() != null) {
                p.display();
            } else {
                System.out.println(p.getName() + " has no reserved car.");
            }
        }

    }
}