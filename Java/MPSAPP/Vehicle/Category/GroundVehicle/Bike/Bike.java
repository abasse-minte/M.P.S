package MPSAPP.Vehicle.Category.GroundVehicle.Bike;

import MPSAPP.Vehicle.VehicleFeatures.IVehiculeFeatures;
import MPSAPP.Vehicle.Dimension.BikeDimension.BikeDimension;
import MPSAPP.Vehicle.Category.GroundVehicle.GroundVehicle;

public class Bike extends GroundVehicle {
    public Bike(IVehiculeFeatures vehicle, BikeDimension dimension) {
        super(vehicle, dimension);
        this.vehicle.setCategory("Bike");
    }
}
