package io.github.Ahibba12345.dmvinfo;

public abstract class Vehicle {
    private String vin;
    private int manufactureYear;
    private final VehicleTypes vehicleTypes;

    public Vehicle(String vin, int manufactureYear, VehicleTypes vehicleTypes) {
        this.vin = vin;
        this.manufactureYear = manufactureYear;
        this.vehicleTypes = vehicleTypes;

    }

    public String getVin() {
        return vin;
    }

    public int getManufactureYear() {
        return manufactureYear;
    }

    public VehicleTypes getVehicleTypes() {
        return vehicleTypes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vehicle Information:\n");
        sb.append("VIN: ").append(vin).append("\n");
        sb.append("Manufacture Year: ").append(manufactureYear).append("\n");
        sb.append("Vehicle Type: ").append(vehicleTypes).append("\n");
        return sb.toString();
    }

    @Override
    protected int toString(int tabLevel, StringBuilder sb) {
        String tabs ="\t".repeat(tabLevel);
        sb.append(tabs).append("Vehicle Information:\n");
        String newTabs = "\t".repeat(tabLevel +1 );
        sb.append(newTabs).append("VIN: ").append(vin).append("\n");
        sb.append(newTabs).append("Manufacture Year: ").append(manufactureYear).append("\n");
        sb.append(newTabs).append("Vehicle Type: ").append(vehicleTypes.toString(tabLevel +1)).append("\n");
        return tabLevel +1;
    }
}
