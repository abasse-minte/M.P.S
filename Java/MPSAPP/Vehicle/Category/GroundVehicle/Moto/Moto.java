package MPSAPP.Vehicle.Category.GroundVehicle.Moto;

import MPSAPP.Vehicle.VehicleFeatures.IVehiculeFeatures;
import MPSAPP.Vehicle.Dimension.MotoDimension.MotoDimension;
import MPSAPP.Vehicle.Category.GroundVehicle.GroundVehicle;

public class Moto extends GroundVehicle {
    public Moto(IVehiculeFeatures vehicle, MotoDimension dimension) {
        super(vehicle, dimension);
        this.vehicle.setCategory("Moto");
    }
}
