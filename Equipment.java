public class Equipment {

    private String id;
    private String name;
    private double dailyRate;
    private String status;

    public Equipment(String id, String name, double dailyRate, String status) {
        this.id = id;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}