package clases;

public class Coche {
    private String modelo;
    private int velocidad;
    private String marca;
    public Coche() {
    }

    public Coche(String modelo, String marca, int velocidad) {
        this.modelo = modelo;
        this.marca = marca;
        this.velocidad = velocidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void acelerar (int velocidad) {
        setVelocidad(this.getVelocidad() + velocidad);
    }
    public void frenar (int velocidad) {
        setVelocidad(this.getVelocidad() - velocidad);
    }
}
