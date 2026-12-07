public class ElectronicEquipment extends Equipment {

    public ElectronicEquipment(String id, String name, double dailyRate) {
        super(id, name, dailyRate);
    }

    @Override 
    public double getExtraCharge() {
        return 100.00;
    }

    @Override 
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge();
    }
}