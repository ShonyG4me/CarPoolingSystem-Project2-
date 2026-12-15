public class Car {

    private String code;
    private int maxCapacity;
    private final Route route;

    //Con
    public Car(Route route, int maxCapacity, String code) {
        this.route = route;
        this.maxCapacity = maxCapacity;
        this.code = code;
    }

    //getter & Sitter Code
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    //getter & Sitter maxCapacity
    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    //getter & Sitter route //no sit BC route final
    public Route getRoute() {
        return route;
    }


}

