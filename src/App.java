public class App {
    
    private static void imprimirCoordenadas(String mensaje, Punto punto) {
        System.out.println(mensaje + punto.getPuntoX() + ", " + punto.getPuntoY());
    }
    
    public static void main(String[] args) {
        Punto a = new Punto(1, 1);
        Punto b = new Punto();

        imprimirCoordenadas("Coordenadas iniciales del punto A: ", a);
        imprimirCoordenadas("Coordenadas iniciales del punto B: ", b);

        // Actualiza las coordenadas del punto A
        a.setPuntoX(4);
        a.setPuntoY(5);
        imprimirCoordenadas("Coordenadas del punto A después de modificar: ", a);
        a.MostrarCoordenadas();

        // Actualiza las coordenadas del punto B
        b.setPuntoX(1);
        b.setPuntoY(2);
        imprimirCoordenadas("Coordenadas del punto B después de modificar: ", b);
        b.MostrarCoordenadas("Coordenadas del punto B: ");

        // Mueve los puntos y muestra sus nuevas posiciones
        a.mover(1, 0);
        System.out.println("Punto A después de mover:");
        a.MostrarCoordenadas();

        b.mover(2, 1);
        System.out.println("Punto B después de mover:");
        b.MostrarCoordenadas();

        // Calcula y muestra la distancia entre A y B
        System.out.println("Distancia entre A y B: " + a.Distancia(b));
        System.out.println("Distancia entre B y A: " + b.Distancia(a));
    }
}
