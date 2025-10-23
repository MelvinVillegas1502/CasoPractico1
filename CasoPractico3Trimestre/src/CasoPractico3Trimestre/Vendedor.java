/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CasoPractico3Trimestre;


public class Vendedor {

    // Atributos privados 
    private String nombre;
    private String apellido;
    private String cedula;
    private String codigo;
    private String sucursal;
    private int Vehiculo; 
    private String empresa;
    private int mes;
    private double totalFacturas;
    private double comisiones;
    private int puntos;
    private int cantidadFacturas;

    //  Constructor :) 
    public Vendedor(String nombre, String apellido, String cedula, String codigo,
            String sucursal, int Vehiculo, String empresa, int mes) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.codigo = codigo;
        this.sucursal = sucursal;
        this.Vehiculo = Vehiculo;
        this.empresa = empresa;
        this.mes = mes;
        this.totalFacturas = 0;
        this.comisiones = 0;
        this.puntos = 0;
        this.cantidadFacturas = 0;
    }

    //  Métodos

    // Aqui se convierte el mes de numero a letra 
    public String mes() {
        String[] nombresMes = {"Inválido", "enero", "febrero", "marzo", "abril", "mayo", "junio",
            "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};
        if (mes < 1 || mes > 12) {
            return "Inválido";
        }
        return nombresMes[mes];
    }

    // Aqui se calcula el 1%
    public double calculaPuntoExtra(double monto) {
        return monto * 0.01;
    }

    // Aqui agregamos la factura y calculamos los bonos 
    public void agregarFactura(double monto, int electricos, int automotrices, int construccion) {
        double bono = 0;
        int puntosFactura = 0;

        if (electricos > 0 && automotrices > 0 && construccion > 0) {
            bono += monto * 0.10;
            puntosFactura += 3;
        } else {
            // Eléctricos
            if (electricos >= 3) {
                bono += monto * 0.04;
            } else {
                bono += monto * 0.02;
            }
            bono += calculaPuntoExtra(monto);
            puntosFactura += 1;

            // Automotrices
            if (automotrices > 4) {
                bono += monto * 0.04;
            } else {
                bono += monto * 0.02;
            }
            puntosFactura += 1;

            // Construcción
            if (construccion > 0) {
                bono += monto * 0.08;
                puntosFactura += 2;
            }
        }

        // Monto 
        if (monto > 50000) {
            bono += monto * 0.05;
            puntosFactura += 1;
        }

        this.totalFacturas += monto;
        this.comisiones += bono;
        this.puntos += puntosFactura;
        this.cantidadFacturas++;
    }

    // Aqui se aplica el bono extra si lo cumple :)
    public boolean aplicarBonoExtra() {
        if (cantidadFacturas > 3 || totalFacturas > 300000) {
            this.comisiones += 20000;
            return true;
        }
        return false;
    }

    //  Aqui se calcula el 20% adicional de todas las facturas
    public double CalculoPuntosExtra() {
        return this.totalFacturas * 0.20;
    }

 
    public String getNombreCompleto() {
        return this.nombre + " " + this.apellido;
    }

    //  Getters y Setters 

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    public int getVehiculo() {
        return Vehiculo;
    }

    public void setVehiculo(int Vehiculo) {
        this.Vehiculo = Vehiculo;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public double getTotalFacturas() {
        return totalFacturas;
    }

    public void setTotalFacturas(double totalFacturas) {
        this.totalFacturas = totalFacturas;
    }

    public double getComisiones() {
        return comisiones;
    }

    public void setComisiones(double comisiones) {
        this.comisiones = comisiones;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public int getCantidadFacturas() {
        return cantidadFacturas;
    }

    public void setCantidadFacturas(int cantidadFacturas) {
        this.cantidadFacturas = cantidadFacturas;
    }
}



