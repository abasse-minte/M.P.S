package MPSAPP.Vehicle.VehicleFeatures.VehiculeDecorator;

import MPSAPP.Vehicle.VehicleFeatures.*;

public abstract class VehiculeDecorator {
    protected IVehiculeFeatures vehicle;
    public VehiculeDecorator(IVehiculeFeatures vehicle){
        this.vehicle = vehicle;
    }
}
