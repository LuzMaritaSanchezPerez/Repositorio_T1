/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.t1;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class ControladorPaciente {
    private ArrayList<Paciente> lista = new ArrayList<>();

    public void agregarPaciente(Paciente p) {
        lista.add(p);
    }

    public void listarPacientes() {
        if (lista.isEmpty()) {
            System.out.println("No hay pacientes registrados");
        } else {
            for (Paciente p : lista) {
                System.out.println(p);
                System.out.println("----------------------");
            }
        }
    }
}
