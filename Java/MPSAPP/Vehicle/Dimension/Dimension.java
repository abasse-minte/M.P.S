/*
 * Packages
 * */
package MPSAPP.Vehicle.Dimension;

import MPSAPI.Check.Check;

/*
 * Class
 * Stores the main dimensions of an object and computes its front surface.
 * */
public abstract class Dimension implements IDimension {
    public float length;
    public float width;
    public float height;
    public float coefficient;
    public float diameter;
    public static final float MAX = 1000f;

    /*
     * Constructors
     */

    /*
    * Car, Moto, Bike
    * @param width
    * @param height
    * @param coefficient
    * */
    public Dimension(float width, float height, float coefficient) {
        validateThree(width, height, coefficient);
        this.width = width;
        this.height = height;
        this.coefficient = coefficient;
    }

    /*
     * Plane
     * @param diameter
     * */
    public Dimension(float diameter) {
        validateOne(diameter);
        this.diameter = diameter;
    }



    /*
     * Getters
     * */
    @Override public float getLength()       { return this.length; }
    @Override public float getWidth()        { return this.width; }
    @Override public float getHeight()       { return this.height; }
    @Override public float getCoefficient()  { return this.coefficient; }
    @Override public float getDiameter()  { return this.diameter; }

    /*
     * Setters
     * */
    @Override public void setLength(float length)           { Check.pos(length, "length"); this.length = length; }
    @Override public void setWidth(float width)             { Check.pos(width, "width");   this.width  = width; }
    @Override public void setHeight(float height)           { Check.pos(height, "height"); this.height = height; }
    @Override public void setCoefficient(float coefficient){ Check.pos(coefficient, "coefficient"); this.coefficient = coefficient; }
    @Override public void setDiameter(float diameter){ Check.pos(diameter, "coefficient"); this.diameter = diameter; }

    /*
     * Methods
     * */
    /*
     * Car, Moto, Bike
     * @param width
     * @param height
     * @param coefficient
     * */
    private static void validateThree(float width, float height, float coefficient) {
        Check.posBelow(width,  MAX, "width");
        Check.posBelow(height, MAX, "height");
        Check.range(coefficient, 0, 1, "coefficient");
    }

    /*
     * Plane
     * @param diameter
     * */
    private static void validateOne(float diameter) {
        Check.posBelow(diameter, MAX, "diameter");
    }



}