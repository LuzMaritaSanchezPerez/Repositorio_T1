/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospital.t1;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class HospitalT1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ControladorPaciente ctrl = new ControladorPaciente();

        int opcion;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Mostrar pacientes");
            System.out.println("0. Salir");
            System.out.print("Ingrese opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    Paciente p = new Paciente();

                    while (true) {
                        try {
                            System.out.print("Apellidos: ");
                            p.setApellidos(sc.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    while (true) {
                        try {
                            System.out.print("Nombre: ");
                            p.setNombre(sc.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    System.out.print("Fecha nacimiento: ");
                    p.setFechaNaci(sc.nextLine());

                    while (true) {
                        try {
                            System.out.print("Tipo documento (DNI/CE): ");
                            p.setTipodedoc(sc.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    while (true) {
                        try {
                            System.out.print("Numero documento: ");
                            p.setDocID(sc.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    while (true) {
                        try {
                            System.out.print("Celular: ");
                            p.setCelular(sc.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    while (true) {
                        try {
                            System.out.print("Correo: ");
                            p.setCorreo(sc.nextLine());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    System.out.print("¿Tiene alergia? (1=Si / 2=No): ");
                    int r = sc.nextInt();
                    sc.nextLine();

                    if (r == 1) {
                        p.setAlergia(true);

                        while (true) {
                            try {
                                System.out.print("Tipo alergia (Medicamentos/Alimentos/Ambos): ");
                                p.setTipoAler(sc.nextLine());
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }

                        System.out.print("Detalle alergia: ");
                        p.setDetAlerg(sc.nextLine());

                    } else {
                        p.setAlergia(false);
                    }

                    System.out.print("Tipo de sangre: ");
                    p.setTipoSangre(sc.nextLine());

                    ctrl.agregarPaciente(p);

                    System.out.println("Paciente registrado correctamente");
                    break;

                case 2:
                    ctrl.listarPacientes();
                    break;

                case 0:
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 0);
    }
    
}
