/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.t1;

/**
 *
 * @author Usuario
 */
public class Paciente {
    private String apellidos;
    private String nombre;
    private String fechaNaci;
    private String tipodedoc;
    private String docID;
    private String celular;
    private String correo;
    private boolean alergia;
    private String tipoAler;
    private String detAlerg;
    private String tipoSangre;

    public Paciente() {}

    // SETTERS CON VALIDACIONES

    public void setApellidos(String apellidos) {
        if (apellidos.length() >= 2) {
            this.apellidos = apellidos;
        } else {
            throw new IllegalArgumentException("Apellido invalido");
        }
    }

    public void setNombre(String nombre) {
        if (nombre.length() >= 2) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("Nombre invalido");
        }
    }

    public void setFechaNaci(String fechaNaci) {
        this.fechaNaci = fechaNaci;
    }

    public void setTipodedoc(String tipodedoc) {
        if (tipodedoc.equalsIgnoreCase("DNI") || tipodedoc.equalsIgnoreCase("CE")) {
            this.tipodedoc = tipodedoc.toUpperCase();
        } else {
            throw new IllegalArgumentException("Solo DNI o CE");
        }
    }

    public void setDocID(String docID) {
        if (tipodedoc.equalsIgnoreCase("DNI") && docID.length() == 8) {
            this.docID = docID;
        } else if (tipodedoc.equalsIgnoreCase("CE") && docID.length() == 9) {
            this.docID = docID;
        } else {
            throw new IllegalArgumentException("Documento invalido");
        }
    }

    public void setCelular(String celular) {
        if (celular.length() == 9) {
            this.celular = celular;
        } else {
            throw new IllegalArgumentException("Celular debe tener 9 digitos");
        }
    }

    public void setCorreo(String correo) {
        if (correo.contains("@") && correo.contains(".com")) {
            this.correo = correo;
        } else {
            throw new IllegalArgumentException("Correo invalido");
        }
    }

    public void setAlergia(boolean alergia) {
        this.alergia = alergia;
    }

    public void setTipoAler(String tipoAler) {
        if (tipoAler.equalsIgnoreCase("Medicamentos") ||
            tipoAler.equalsIgnoreCase("Alimentos") ||
            tipoAler.equalsIgnoreCase("Ambos")) {

            this.tipoAler = tipoAler;
        } else {
            throw new IllegalArgumentException("Tipo de alergia invalido");
        }
    }

    public void setDetAlerg(String detAlerg) {
        this.detAlerg = detAlerg;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    @Override
    public String toString() {
        return "\nPaciente" +
               "\nNombre: " + nombre + " " + apellidos +
               "\nFecha Nac: " + fechaNaci +
               "\nDocumento: " + tipodedoc + " - " + docID +
               "\nCelular: " + celular +
               "\nCorreo: " + correo +
               "\nAlergia: " + (alergia ? "Si" : "No") +
               "\nTipo Alergia: " + tipoAler +
               "\nDetalle: " + detAlerg +
               "\nTipo Sangre: " + tipoSangre;
    }
}
