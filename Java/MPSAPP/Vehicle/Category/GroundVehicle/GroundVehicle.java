package MPSAPP.Vehicle.Category.GroundVehicle;

import MPSAPP.Calculation.FrontalSurface.FrontalSurface;
import MPSAPP.Vehicle.Dimension.IDimension;
import MPSAPP.Vehicle.VehicleFeatures.IVehiculeFeatures;
import MPSAPP.Vehicle.Category.AbstractVehicle;

public abstract class GroundVehicle extends AbstractVehicle implements IGroundVehicle {

    public GroundVehicle(IVehiculeFeatures vehicle, IDimension dimension) {
        super(vehicle, dimension, FrontalSurface.calculation(
                dimension.getWidth(),
                dimension.getHeight(),
                dimension.getCoefficient()
        ));
    }

    public float getCoefficient() { return this.dimension.getCoefficient(); }
}
