package MPSAPP.Vehicle.Dimension;

public interface IDimension {
    float getLength();
    float getHeight();
    float getWidth();
    float getCoefficient();
    float getDiameter();
    void setCoefficient(float frontSurface);
    void setHeight(float height);
    void setLength(float length);
    void setWidth(float width);
    void setDiameter(float diameter);
}
