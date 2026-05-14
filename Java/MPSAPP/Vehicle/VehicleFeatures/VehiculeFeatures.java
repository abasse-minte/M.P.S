package MPSAPP.Vehicle.VehicleFeatures;

public class VehiculeFeatures implements IVehiculeFeatures {
    protected String name; //
    protected String category; //

    // Constructor

    public VehiculeFeatures(String name) {
        this.name = sanitizeName(name);
    }

    // Methods

    private static String sanitizeName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or blank");

        String trimmed = name.strip();

        if (!trimmed.matches("[a-zA-Z0-9._-]+"))
            throw new IllegalArgumentException("Name contains invalid characters: " + trimmed);

        return trimmed;
    }

    // IVehiculeFactory -> IGetVehiculeFactory

    @Override
    public String getNom(){
        return this.name;
    }
    @Override
    public String getCategory(){
        return this.category;
    }

    // IVehiculeFactory -> ISetVehiculeFactory

    @Override
    public void setNom(String name) {
        this.name = sanitizeName(name);
    }
    @Override
    public void setCategory(String category){
        this.category = category;
    }

    /*
    * Faire une vrai vehicule factory
    * Passer à l'étape 2
    * */
}
