package model;

public class ProductoElectrodomestico extends Producto {

    private int garantia;

    public ProductoElectrodomestico(String codigo, String descripcion, double precioUnitario, int garantia) {
        super(codigo, descripcion, precioUnitario);
        this.garantia=garantia;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        if (garantia < 0) {
            throw new IllegalArgumentException("La garantía no puede ser negativa");
        }
        this.garantia = garantia;
    }

}
