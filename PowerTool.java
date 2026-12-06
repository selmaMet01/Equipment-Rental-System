public class PowerTool extends Equipment {
    
    public PowerTool(String id, String name, double dailyRate) {
        super(id, name, dailyRate);
    }

    @Override 
    public double getExtraCharge() {
        return 50.00;
    }

    @Override 
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge();
    }
}
