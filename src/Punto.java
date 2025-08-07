public class Punto {

    private double PuntoX;  // coordenada X del punto
    private double PuntoY;  // coordenada Y del punto

    // Constructor que inicializa las coordenadas del punto
    public Punto(double x, double y) {
        this.PuntoX = x;
        this.PuntoY = y;
    }
    
    // Constructor por defecto que inicializa las coordenadas a 0.0
    public Punto() {
        this(0.0, 0.0);
    }

    public double getPuntoX() {
        return PuntoX;
    }

    public void setPuntoX(double nuevoPX) {
        this.PuntoX = nuevoPX;
    }

    public double getPuntoY() {
        return PuntoY;
    }
    
    public void setPuntoY(double nuevoPY) {
        this.PuntoY = nuevoPY;
    }

    // Método para mover el punto usando double
    public void mover(double dx, double dy) {
        this.PuntoX += dx;
        this.PuntoY += dy;
    }
    
    // Sobrecarga opcional para mover con parámetros enteros
    public void mover(int dx, int dy) {
        mover((double) dx, (double) dy);
    }

    public double Distancia(Punto otroPunto) {
        double dx = this.PuntoX - otroPunto.PuntoX;
        double dy = this.PuntoY - otroPunto.PuntoY;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Punto{");
        sb.append("PuntoX=").append(PuntoX);
        sb.append(", PuntoY=").append(PuntoY);
        sb.append('}');
        return sb.toString();
    }

    public void MostrarCoordenadas() {
        System.out.println("Punto: (" + PuntoX + ", " + PuntoY + ")");
    }
    
    public void MostrarCoordenadas(String mensaje) {
        System.out.println(mensaje + "(" + PuntoX + ", " + PuntoY + ")");
    }
}