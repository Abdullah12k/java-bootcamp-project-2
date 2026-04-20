public class Car {
    private String code;
    private Route fixedRoute;
    private int maximumCapacity;

    public Car(){

    }
    public Car(String code, Route fixedRoute, int maximumCapacity) {
        this.code = code;
        this.fixedRoute = fixedRoute;
        this.maximumCapacity = maximumCapacity;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Route getFixedRoute() {
        return fixedRoute;
    }

    public void setFixedRoute(Route fixedRoute) {
        this.fixedRoute = fixedRoute;
    }

    public int getMaximumCapacity() {
        return maximumCapacity;
    }

    public void setMaximumCapacity(int maximumCapacity) {
        this.maximumCapacity = maximumCapacity;
    }
}
