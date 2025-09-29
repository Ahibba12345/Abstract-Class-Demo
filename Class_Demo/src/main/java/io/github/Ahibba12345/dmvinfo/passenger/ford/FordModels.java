package io.github.Ahibba12345.dmvinfo.passenger.ford;

import io.github.Ahibba12345.dmvinfo.passenger.Makes;
import io.github.Ahibba12345.dmvinfo.passenger.PassengerVehicle;

public class FordModels extends PassengerVehicle {

    private final Models model;

    public FordModels(
            String vin,
            int manufactureYear,
            Models model
    ) {
        super(vin, manufactureYear, Makes.FORD);
        this.model = model;
    }

    public Models getModel() {
        return model;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(toString(0,sb));
        return sb.toString();
    }

    @Override
    protected int toString(int tabLevel, StringBuilder sb) {
        int newTableLevel = super.toString(tabLevel, sb);
        String tabs = "\t".repeat(newTableLevel);
        sb.append(tabs).append("Model: ").append(model).append("\n");
        return newTableLevel;
    }
}

