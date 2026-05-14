// MPSAPP/Vehicle/Category/AbstractVehicle.java
package MPSAPP.Vehicle.Category;

import MPSAPP.Vehicle.Dimension.IDimension;
import MPSAPP.Vehicle.VehicleFeatures.VehiculeDecorator.VehiculeDecorator;
import MPSAPP.Vehicle.VehicleFeatures.IVehiculeFeatures;

public abstract class AbstractVehicle extends VehiculeDecorator implements IVehicle {
    protected final IDimension dimension;
    protected final float frontSurface;

    public AbstractVehicle(IVehiculeFeatures vehicle, IDimension dimension, float frontSurface) {
        super(vehicle);
        this.dimension = dimension;
        this.frontSurface = frontSurface;
    }

    public float getFrontSurface()  { return this.frontSurface; }
    public float getWidth()         { return this.dimension.getWidth(); }
    public float getHeight()        { return this.dimension.getHeight(); }
    public float getLength()        { return this.dimension.getLength(); }
}