public class Main {
    static void main() {
        Pedido p1 = new Pedido.Builder()
                .conPlatoPrincipal("Bandeja Paisa")
                .conEntrada("Empanadas")
                .conBebida("Jugo de lulo")
                .conPostre("Tres leches")
                .build();

        Pedido p2 = new Pedido.Builder()
                .conPlatoPrincipal("Sancocho")
                .conObservaciones("Sin cilantro")
                .build();
        System.out.println(p1);
        System.out.println(p2);

        Pedido p3 = new Pedido.Builder().conBebida("Agua").build();
    }
}
