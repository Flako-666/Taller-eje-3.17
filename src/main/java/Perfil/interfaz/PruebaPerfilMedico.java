package Perfil.interfaz;

import Perfil.negocio.PerfilMedico;
import javax.swing.JOptionPane;

public class PruebaPerfilMedico {

    public static void main(String[] args) {

        String nombre, apellido, sexo;
        int  anio;
        double altura, peso;

        nombre = JOptionPane.showInputDialog("Ingrese nombre:");
        apellido = JOptionPane.showInputDialog("Ingrese apellido:");
        sexo = JOptionPane.showInputDialog("Ingrese sexo:");


        anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese año de nacimiento en número:"));

        altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese altura (cm):"));
        peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese peso (kg):"));

        PerfilMedico p1 = new PerfilMedico(nombre, apellido, sexo, anio, altura, peso);

        System.out.println("Nombre: " + p1.getNombre());
        System.out.println("Apellido: " + p1.getApellido());
        System.out.println("Sexo: " + p1.getSexo());
        System.out.println("Fecha nacimiento: " + p1.getAnio());
        System.out.println("Altura: " + p1.getAltura());
        System.out.println("Peso: " + p1.getPeso());

        System.out.println("Edad: " + p1.calcularEdad());
        System.out.println("Frecuencia maxima: " + p1.frecuenciaMaxima());
        System.out.println("Rango esperado: " + p1.frecuenciaEsperada());

        System.out.println("BMI: " + p1.calcularBMI());

        // Tabla BMI
        System.out.println("\nTABLA BMI:");
        System.out.println("Bajo peso: < 18.5");
        System.out.println("Normal: 18.5 - 24.9");
        System.out.println("Sobrepeso: 25 - 29.9");
        System.out.println("Obeso: >= 30");
    }
}