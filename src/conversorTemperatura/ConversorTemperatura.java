package conversorTemperatura;

import java.util.Scanner;

/**
 * Clase para convertir temperaturas de Celsius a Fahrenheit.
 * Solicita al usuario una temperatura en Celsius, realiza la conversión
 * e imprime el resultado en Fahrenheit.
 * 
 * @author Luis Romero F.
 */
public class ConversorTemperatura {

    /**
     * Método principal que ejecuta el conversor de temperatura.
     *      
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar temperatura en Celsius al usuario
        System.out.print("Ingrese la temperatura en grados Celsius: ");
        double temperaturaCelsius = scanner.nextDouble();

        // Convertir a Fahrenheit (¡Punto de interrupción aquí!)
        double temperaturaFahrenheit = convertirCelsiusAFahrenheit(temperaturaCelsius);

        // Mostrar resultado
        System.out.println(temperaturaCelsius + " °C equivale a " + temperaturaFahrenheit + " °F");

        scanner.close();
    }

    /**
     * Convierte una temperatura en grados Celsius a Fahrenheit.
     * 
     * @param celsius Temperatura en grados Celsius.
     * @return Temperatura equivalente en grados Fahrenheit.
     */
    public static double convertirCelsiusAFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32; // Fórmula de conversión
    }
}