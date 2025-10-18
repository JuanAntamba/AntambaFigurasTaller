import figuras.*;

public class Main {
    public static void main(String[] args) {

        Figura c = new Circulo(5);
        Figura r = new Rectangulo(4, 6);
        Figura t = new Triangulo(3, 4, 3, 4, 5);

        Figura[] figuras = {c, r, t};

        for (Figura f : figuras) {
            f.mostrarInfo();
            System.out.println("Área: " + f.calcularArea());
            System.out.println("Perímetro: " + f.calcularPerimetro());
            System.out.println("----------------------");
        }
    }
}
