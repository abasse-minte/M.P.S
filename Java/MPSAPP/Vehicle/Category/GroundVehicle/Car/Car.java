package MPSAPP.Vehicle.Category.GroundVehicle.Car;

import MPSAPP.Vehicle.VehicleFeatures.IVehiculeFeatures;
import MPSAPP.Vehicle.Dimension.CarDimension.CarDimension;
import MPSAPP.Vehicle.Category.GroundVehicle.GroundVehicle;

public class Car extends GroundVehicle {
    public Car(IVehiculeFeatures vehicle, CarDimension dimension) {
        super(vehicle, dimension);
        this.vehicle.setCategory("Car");
    }
}

