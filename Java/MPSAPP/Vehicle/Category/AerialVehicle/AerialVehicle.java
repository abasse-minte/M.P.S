package MPSAPP.Vehicle.Category.AerialVehicle;

import MPSAPP.Calculation.FrontalSurface.FrontalSurface;
import MPSAPP.Vehicle.Dimension.IDimension;
import MPSAPP.Vehicle.VehicleFeatures.IVehiculeFeatures;
import MPSAPP.Vehicle.Category.AbstractVehicle;

public abstract class AerialVehicle extends AbstractVehicle {

    public AerialVehicle(IVehiculeFeatures vehicle, IDimension dimension) {
        super(vehicle, dimension, FrontalSurface.calculation(
                dimension.getDiameter()
        ));
    }
}