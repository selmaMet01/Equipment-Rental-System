public class Equipment {

    String id;
    String name;
    double dailyRate;
    String status;

    public Equipment(String id, String name, double dailyRate, String status) {
        this.id = id;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }
}