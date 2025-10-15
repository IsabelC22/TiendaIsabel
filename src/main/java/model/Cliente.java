package model;

public abstract class Cliente {

    private int cedula;
    private String nombre;
    private String direccion;
    private String correo;

    public Cliente ( int cedula, String nombre, String correo, String direccion){

        setCedula(cedula);
        setNombre(nombre);
        setCorreo(correo);
        setDireccion(direccion);

    }

    public int getCedula(){

        return cedula;
    }

    public void setCedula(int cedula){

        if(cedula<=0){

            throw new IllegalArgumentException("La cedula debe ser mayor a 0");



        }
        this.cedula=cedula;
    }

    public String getCorreo(){

        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank() || !correo.contains("@")) {
            throw new IllegalArgumentException("El correo no puede estar vacío y debe contener '@'");
        }
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public abstract double calcularDescuento();
}
