package model;

public class ClienteFrecuente extends Cliente {



        private int puntosFidelidad;



        public ClienteFrecuente(int cedula, String nombre, String direccion, String correo, int puntosFidelidad){

            super(cedula, nombre, correo,direccion);
            this.puntosFidelidad= puntosFidelidad;



        }

    public int getPuntosFidelidad() {
        return puntosFidelidad;
    }

    public void setPuntosFidelidad(int puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }


    public double calcularDescuento() {

        return 0.05;
    }




    }

