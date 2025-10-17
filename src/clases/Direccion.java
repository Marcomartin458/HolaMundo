package clases;

public class Direccion {
    private String calle;
    private int piso;
    private int portal;
    private char letra;

    public Direccion() {
    }

    public Direccion(int numero, String calle, int portal, char letra) {
        this.piso = numero;
        this.calle = calle;
        this.portal = portal;
        this.letra = letra;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int numero) {
        this.piso = numero;
    }

    public int getPortal() {
        return portal;
    }

    public void setPortal(int portal) {
        this.portal = portal;
    }

    public char getLetra() {
        return letra;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }
}
