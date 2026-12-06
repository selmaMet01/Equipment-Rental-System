public class Equipment implements Rentable {

    private String id;
    private String name;
    private double dailyRate;
    private String status;

    public Equipment(String id, String name, double dailyRate) {
        this.id = id;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    public void displayInfo() {
        System.out.println("Equipment ID: " + id);
        System.out.println("Equipment Name: " + name);
        System.out.println("Daily Rate: PHP" + dailyRate);
        System.out.println("Status:" + status);
        System.out.println("------------------------------");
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

    @Override 
    public void rent(int days) {
        if(status.equals("Available")) {
            status = "Rented";
        }
    }

    @Override 
    public void returnItem() {
        status = "Available";
    }
}