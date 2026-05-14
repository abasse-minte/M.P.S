package MPSAPP.Calculation.FrontalSurface;

import MPSAPI.Check.Check;

public class FrontalSurface implements IFrontalSurface{
    /*
    * Frontal surface with width, height, and coefficent for bike, moto, car
    * */
    public static float calculation(float width, float height, float coefficient) {
        Check.range(coefficient, 0, 1, "coefficient");
        return coefficient * width * height;
    }
/*
* Frontal surface with only the diameter, for plane*/
    public static float calculation(float diameter) {
        Check.pos(diameter, "diameter");
        return (float)(Math.PI * Math.pow(diameter / 2, 2));
    }
}
