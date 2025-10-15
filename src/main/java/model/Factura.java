package model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Factura {

    private int codigo;
    private LocalDate fecha;
    private double total;
    private Cliente cliente;
    private Tienda ownedByTienda;
    private List <DetalleFactura> listaDetalleFactura;

    public Factura(int codigo, Cliente cliente, Tienda tienda) {
        this.codigo = codigo;
        this.fecha = LocalDate.now();  // la fecha actual
        this.cliente = cliente;
        this.ownedByTienda = tienda;
        this.listaDetalleFactura = new ArrayList<>();
        this.total = 0;
    }


    // Getters
    public int getCodigo() {
        return codigo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getTotal() {
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Tienda getOwnedByTienda() {
        return ownedByTienda;
    }

    public List<DetalleFactura> getListaDetalleFactura() {
        return listaDetalleFactura;
    }

    public double calcularTotal() {
        double suma = 0;
        for (DetalleFactura d : listaDetalleFactura) {
            suma += d.getSubtotal();
        }

        double descuento = cliente.calcularDescuento();
        total = suma - (suma * descuento);

        return total;
    }


}








