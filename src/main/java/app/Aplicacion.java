package app;

import model.*;


public class Aplicacion {

    public static void main (String []args){


        Tienda tienda = new Tienda("Tienda", "345131");
        ClienteCorporativo cliente1 = new ClienteCorporativo(23462, "Carlos", "Cra27#A5", "carl@gmail.com", "34566", 0.5);
        ClienteFrecuente cliente2 = new ClienteFrecuente(234556, "Lucas", "Cra 5#8", "lucz@gmail.com", 45);

        tienda.registrarCliente(cliente1);
        tienda.registrarCliente(cliente2);

        ProductoElectrodomestico producto1 = new ProductoElectrodomestico("2456", "Nevera", 1500000, 10);
        ProductoElectrodomestico producto2 = new ProductoElectrodomestico("6789", "Lavadora", 1200000, 8);

        tienda.registrarProducto(producto1);
        tienda.registrarProducto(producto2);

        Factura factura = new Factura(1245, cliente2, tienda);

        factura.getListaDetalleFactura().add(new DetalleFactura(1, producto1.getPrecioUnitario() * 1));
        factura.getListaDetalleFactura().add(new DetalleFactura(2, producto2.getPrecioUnitario() * 2));


        double total = factura.calcularTotal();

        System.out.println("===== FACTURA =====");
        System.out.println("Código: " + factura.getCodigo());
        System.out.println("Cliente: " + factura.getCliente().getNombre());
        System.out.println("Fecha: " + factura.getFecha());


        System.out.println("Productos comprados:");
        System.out.println("-------------------------");
        for (int i = 0; i < factura.getListaDetalleFactura().size(); i++) {
            DetalleFactura detalle = factura.getListaDetalleFactura().get(i);
            Producto producto = tienda.getListaProductos().get(i);

            System.out.println(producto.getDescripcion() + " - Cantidad: " + detalle.getCantidad() + " - Subtotal: $" + detalle.getSubtotal());
        }

        System.out.println("-------------------------");
        System.out.println("Descuento aplicado: " + (factura.getCliente().calcularDescuento() * 100) + "%");
        System.out.println("Total A Pagar: $" + total);
    }
}




