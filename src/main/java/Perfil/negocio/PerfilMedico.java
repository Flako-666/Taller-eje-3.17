package Perfil.negocio;

import java.time.LocalDate;

public class PerfilMedico {

    private String nombre, apellido, sexo;
    private int dia, mes, anio;
    private double altura, peso;

    public PerfilMedico(String nombre, String apellido, String sexo,
                        int anio,
                        double altura, double peso) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.anio = anio;
        this.altura = altura;
        this.peso = peso;
    }

    // GETTERS Y SETTERS
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    // Edad
    public int calcularEdad() {
        int anioActual = LocalDate.now().getYear();
        return anioActual - anio;
    }

    // Frecuencia máxima
    public int frecuenciaMaxima() {
        return 220 - calcularEdad();
    }

    // Rango esperado
    public String frecuenciaEsperada() {
        int max = frecuenciaMaxima();
        double min = max * 0.5;
        double maxR = max * 0.85;
        return min + " - " + maxR;
    }

    // BMI
    public double calcularBMI() {
        double alturaMetros = altura / 100;
        return peso / (alturaMetros * alturaMetros);
    }
}