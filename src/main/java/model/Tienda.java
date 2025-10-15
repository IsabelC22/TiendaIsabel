package model;

import java.util.Optional;
import java.util.LinkedList;
import java.util.List;

public class Tienda {
    private String nombre;
    private String nit;
    private String direccion;
    private List <Cliente> listaClientes;
    private List <Producto> listaProductos;
    private List<Factura> listaFacturas;

    public Tienda(String nombre, String nit) {

        if(nombre==null || nombre.isEmpty() || nit == null || nit.isEmpty()){

            throw new IllegalArgumentException("Datos invalidos, por favor no sea asi");



        }

        this. nombre= nombre;
        this.nit= nit;
        this.direccion= direccion;
        this.listaClientes= new LinkedList<>();
        this.listaProductos= new LinkedList<>();
        this.listaFacturas= new LinkedList<>();

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(List<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public List<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(List<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public List<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(List<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }

    public void registrarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        listaClientes.add(cliente);
    }

    public void registrarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        listaProductos.add(producto);
    }

    public void registrarFactura(Factura factura) {
        if (factura == null) {
            throw new IllegalArgumentException("La factura no puede ser nula");
        }
        listaFacturas.add(factura);
    }

    private Optional<Cliente> buscarCliente(int cedula) {
        return listaClientes.stream()
                .filter(cliente -> cliente.getCedula() == cedula)
                .findFirst();
    }

    private Optional<Producto> buscarProducto(String codigo) {
        return listaProductos.stream()
                .filter(producto -> producto.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
    }

    private Optional<Factura> buscarFactura(int codigo) {
        return listaFacturas.stream()
                .filter(factura -> factura.getCodigo() == codigo)
                .findFirst();
    }






}
