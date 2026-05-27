package maintpe;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        String pathCamiones;
        String pathPaquetes;
        if (args.length >= 2) {
            pathCamiones = args[0];
            pathPaquetes = args[1];
        } else {
            pathCamiones = "src/datasets/Camiones.csv";
            pathPaquetes = "src/datasets/Paquetes.csv";
        }

        Servicios servicios = new Servicios(pathCamiones, pathPaquetes);

        System.out.println("=== Servicio 1: búsqueda por código ===");
        Paquete p = servicios.servicio1("P001");
        if (p != null) {
            imprimirPaquete(p);
        } else {
            System.out.println("No existe paquete con código P001");
        }
        Paquete inexistente = servicios.servicio1("NO_EXISTE");
        System.out.println("Código NO_EXISTE -> " + (inexistente == null ? "null" : imprimirPaqueteLinea(inexistente)));

        System.out.println("\n=== Servicio 2: con alimentos ===");
        for (Paquete x : servicios.servicio2(true)) {
            System.out.println(imprimirPaqueteLinea(x));
        }
        System.out.println("\n=== Servicio 2: sin alimentos ===");
        for (Paquete x : servicios.servicio2(false)) {
            System.out.println(imprimirPaqueteLinea(x));
        }

        System.out.println("\n=== Servicio 3: urgencia 80 a 100 (inclusive) ===");
        for (Paquete x : servicios.servicio3(80, 100)) {
            System.out.println(imprimirPaqueteLinea(x));
        }
    }

    private static void imprimirPaquete(Paquete p) {
        System.out.println(imprimirPaqueteLinea(p));
    }

    private static String imprimirPaqueteLinea(Paquete p) {
        return "id=" + p.getId()
                + ", código=" + p.getCodigoPaquete()
                + ", pesoKg=" + p.getPesoKg()
                + ", alimentos=" + p.isContieneAlimentos()
                + ", urgencia=" + p.getNivelUrgencia();
    }
}
