public class TAREA2CALCULADORA {
    String nombreEstudiante;
    double[] calificaciones = new double[5];

    public TAREA2CALCULADORA(String nombre, double[] califs) {
        this.nombreEstudiante = nombre;
        this.calificaciones = califs;
    }

    public double calcularPromedio(double[] califs) {
        double suma = 0;
        for(int i = 0; i < califs.length; i++) {
            suma = suma + califs[i];
        }
        double promedio = suma / califs.length;
        return promedio;
    }

    public char obtenerCalificacionFinal(double promedio) {
        char letra = ' ';

        if(promedio <= 50) {
            letra = 'F';
        } else if(promedio >= 51 && promedio <= 60) {
            letra = 'E';
        } else if(promedio >= 61 && promedio <= 70) {
            letra = 'D';
        } else if(promedio >= 71 && promedio <= 80) {
            letra = 'C';
        } else if(promedio >= 81 && promedio <= 90) {
            letra = 'B';
        } else if(promedio >= 91 && promedio <= 100) {
            letra = 'A';
        }

        return letra;
    }

    public void imprimirResultados(String nombre, double promedio, char calificacion) {
        System.out.println("Nombre del estudiante: " + nombre);
        System.out.println("Calificación 1: " + calificaciones[0]);
        System.out.println("Calificación 2: " + calificaciones[1]);
        System.out.println("Calificación 3: " + calificaciones[2]);
        System.out.println("Calificación 4: " + calificaciones[3]);
        System.out.println("Calificación 5: " + calificaciones[4]);
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
    }

    public static void main(String[] args) {
        double[] misCalificaciones = {85, 90, 78, 88, 92};

        TAREA2CALCULADORA calculador = new TAREA2CALCULADORA("Juan Pérez", misCalificaciones);

        double promedio = calculador.calcularPromedio(misCalificaciones);

        char letra = calculador.obtenerCalificacionFinal(promedio);

        calculador.imprimirResultados("Juan Pérez", promedio, letra);
    }
}