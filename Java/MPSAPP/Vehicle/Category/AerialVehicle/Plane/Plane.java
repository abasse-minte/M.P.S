package MPSAPP.Vehicle.Category.AerialVehicle.Plane;

import MPSAPP.Vehicle.Category.AerialVehicle.AerialVehicle;
import MPSAPP.Vehicle.VehicleFeatures.IVehiculeFeatures;
import MPSAPP.Vehicle.Dimension.PlaneDimension.PlaneDimension;

public class Plane extends AerialVehicle {
    public Plane(IVehiculeFeatures vehicle, PlaneDimension dimension) {
        super(vehicle, dimension);
        this.vehicle.setCategory("Plane");
    }
}