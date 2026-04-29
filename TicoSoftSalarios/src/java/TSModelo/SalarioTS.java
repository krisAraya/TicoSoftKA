/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TSModelo;

/**
 *
 * @author 34977
 */
public class SalarioTS {
    private int idSalario;
    private int idEmpleado;
    private int anio;
    private int mes;
    private double salarioBruto;
    
    
    public SalarioTS(int idSalario, int idEmpleado, int anio, int mes, double salarioBruto) {
        this.idSalario = idSalario;
        this.idEmpleado = idEmpleado;
        this.anio = anio;
        this.mes = mes;
        this.salarioBruto = salarioBruto;
    
}

    public int getIdSalario() {
        return idSalario;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public int getAnio() {
        return anio;
    }

    public int getMes() {
        return mes;
    }

    public double getSalarioBruto() {
        return salarioBruto;
    }
}
