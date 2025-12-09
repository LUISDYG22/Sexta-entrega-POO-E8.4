package ejerciciop517;

import java.util.Vector;

/**
 *
 * @author Luis Daniel Yepez G
 */
public class ListaEmpleados {
    public Vector lista; 

    public double totalNómina = 0;

    public ListaEmpleados() {
        lista = new Vector(); 
        } 

    public void agregarEmpleado(Empleado a) {
        lista.add(a);
        }
    public double calcularTotalNómina() {
        for (int i = 0; i < lista.size(); i++) { 
            Empleado e = (Empleado) lista.elementAt(i);
            totalNómina = totalNómina + e.calcularNómina();
            }
        return totalNómina;
        }

    public String[][] obtenerMatriz() {
        String datos[][] = new String[lista.size()][3]; 
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = (Empleado) lista.elementAt(i);
            datos[i][0] = e.getNombre();
            datos[i][1] = e.getApellidos();
            datos[i][2] = Double.toString(e.calcularNómina());
            totalNómina = totalNómina + e.calcularNómina();
            }
        return datos;
        }
    public String convertirTexto() {
        String texto = "";
        for (int i = 0; i < lista.size(); i++) { 
            Empleado e = (Empleado) lista.elementAt(i);
            texto = texto + "Nombre = "+ e.getNombre() + "\n" +
            "Apellidos = " + e.getApellidos() + "\n" + "Cargo = " +
            e.getCargo() + "\n" + "Género = " + e.getGénero() + "\n" +
            "Salario = $" + e.getSalarioDia() + "\n" + "Días trabajados =  "+ e.getDiasTrabajados() + "\n" + "Otros ingresos = $" + e.getOtrosIngresos() + "\n" + "Pagos saludo = $"
            + e.getPagosSalud() + "\n" + "Aportes pensiones = $" +
            e.getAportePensiones() + "\n---------\n";
            }

        texto = texto + "Total nómina = $" + String.format("%.2f",
            calcularTotalNómina());
        return texto;
        }
}
