package a.com.ux.strategy.Istrategy;

import java.util.Scanner;

public class NavigatorSC {

    public static void main(String[] args) {

        RouteStrategy strategy = new WalkingStrategy();

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el lugar de origen: ");
        String origen = sc.nextLine();
        System.out.println("Ingrese el destino: ");
        String destino = sc.nextLine();

        System.out.println("Seleccionamos el tipo de navegacion: \n1. Caminando \n2. Transporte Publico \n3. Automovil \n4. Avion");
        int caso = sc.nextInt();

        switch (caso){
            case 1:
                strategy = new WalkingStrategy();
                break;
            case 2:
                strategy = new PublicTransportStrategy();
                break;
            case 3:
                strategy = new RoadStrategy();
                break;
            case 4:
                strategy = new FlyStrategy();
                break;
            default:
                System.out.println("Opcion invalida.");
        }

        strategy.buildRoute(origen, destino);
    }
}





