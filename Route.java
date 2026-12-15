public class Route {

    private String pickAddress;
    private String destAddress;
    private double price;

    //con
    public Route() {
    }

    public Route(String pickAddress, String destAddress, double price) {
        this.pickAddress = pickAddress;
        this.destAddress = destAddress;
        this.price = price;
    }

    //getter & sitter pickAddress
    public String getPickAddress() {
        return pickAddress;
    }

    public void setPickAddress(String pickAddress) {
        this.pickAddress = pickAddress;
    }

    //getter & sitter destAddress
    public String getDestAddress() {
        return destAddress;
    }

    public void setDestAddress(String destAddress) {
        this.destAddress = destAddress;
    }

    //getter & sitter price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
