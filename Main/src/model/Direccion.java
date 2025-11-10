package model;

/**
 * Representa una direccion con calle, ciudad y region
 */

public class Direccion {
    private String calle;
    private String ciudad;
    private String region;

    /**
     * Constructor de la clase Direccion
     * @param calle
     * @param ciudad
     * @param region
     */

    public Direccion(String calle, String ciudad, String region) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.region = region;
    }

    public String getCalle() {
        return calle;
    }
    public void setCalle(String calle) {
        this.calle = calle;
    }
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public String getRegion() {
        return region;
    }
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Retorna una representacion en String de la direccion
     * @return direccion como String
     */

    @Override
    public String toString() {
        return calle + ", " + ciudad + ", " + region + ".";
    }
}