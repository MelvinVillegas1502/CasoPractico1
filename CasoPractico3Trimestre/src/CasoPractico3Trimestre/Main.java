/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CasoPractico3Trimestre;


import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // Aqui llenamos los datos del vendedor 
        String nombre = JOptionPane.showInputDialog("Nombre del agente:");
        String apellido = JOptionPane.showInputDialog("Apellido del agente:");
        String cedula = JOptionPane.showInputDialog("Cédula:");
        String codigo = JOptionPane.showInputDialog("Código:");
        String sucursal = JOptionPane.showInputDialog("Sucursal:");
        String empresa = JOptionPane.showInputDialog("Nombre de la empresa:");
        int vehiculo = Integer.parseInt(JOptionPane.showInputDialog("¿Tiene vehículo? (1 = sí, 0 = no):"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Número del mes (1-12):"));

        Vendedor vendedor = new Vendedor(nombre, apellido, cedula, codigo, sucursal, vehiculo, empresa, mes);

        // Aqui solicitamos la informacion que va a llenar la factura.
        int continuar = 1;
        while (continuar == 1) {
            String cliente = JOptionPane.showInputDialog("Nombre del cliente:");
            String cedulaCliente = JOptionPane.showInputDialog("Cédula del cliente:");
            String codigoFactura = JOptionPane.showInputDialog("Código de la factura:");
            String estadoFactura = JOptionPane.showInputDialog("Estado de la factura:");

            double monto = Double.parseDouble(JOptionPane.showInputDialog("Monto de la factura:"));
            int electricos = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de productos eléctricos:"));
            int automotrices = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de productos automotrices:"));
            int construccion = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de productos de construcción:"));

            vendedor.agregarFactura(monto, electricos, automotrices, construccion);

            continuar = Integer.parseInt(JOptionPane.showInputDialog("¿Quiere ingresar otra factura? (1 = sí, 0 = no):"));
        }

        // Aqui llamamos para que se aplique el bono extra 
        vendedor.aplicarBonoExtra();
        
        
        String tieneVehiculo;

        if (vendedor.getVehiculo() == 1) {
            tieneVehiculo = "sí cuenta con vehículo propio";
        } else {
            tieneVehiculo = "no cuenta con vehículo propio";
}


        // Aqui hacemos que se muestren los resultados finales
        JOptionPane.showMessageDialog(null,
            "El Agente Vendedor \"" + vendedor.getNombreCompleto() + "\" código: " + vendedor.getCodigo() +
            " en el mes de " + vendedor.mes() + ".\n" +
            "• Vendió un total de " + vendedor.getTotalFacturas() + " en facturas\n" +
            "• Obtuvo un total en comisiones de " + vendedor.getComisiones() + "\n" +
            "• Puntos obtenidos por el vendedor: " + vendedor.getPuntos() + "\n" +
            "• El Agente Vendedor " + tieneVehiculo + "\n" +
            "• Sucursal: " + vendedor.getSucursal()
            
        );
    }
}
// 





