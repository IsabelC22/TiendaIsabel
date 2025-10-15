package model;

public class ClienteCorporativo extends Cliente {

    private String nit;
    private double porcentajeDescuento;

    public ClienteCorporativo(int cedula, String nombre, String direccion, String correo, String nit, double porcentajeDescuento) {
        super(cedula, nombre, correo, direccion);
        this.nit=nit;
        this.porcentajeDescuento=porcentajeDescuento;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public double calcularDescuento() {

        return porcentajeDescuento;
    }
}
