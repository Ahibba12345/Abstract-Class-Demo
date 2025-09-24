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
        sb.append("\t").append("VIN: ").append(vin).append("\n");
        sb.append("\t").append("Manufacture Year: ").append(manufactureYear).append("\n");
        sb.append("\t").append("Vehicle Type: ").append(vehicleTypes).append("\n");
        return sb.toString();
    }
}
