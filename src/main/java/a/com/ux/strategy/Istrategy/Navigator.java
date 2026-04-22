package a.com.ux.strategy.Istrategy;

import java.util.Scanner;

public class Navigator {

    public static void main(String[] args) {

        RouteStrategy strategy = new PublicTransportStrategy();

        strategy.buildRoute("Xalapa", "Ciudad de Mexico");

        strategy = new WalkingStrategy();

        strategy.buildRoute("Av. Cordillera", "Zona UV");

        strategy = new RoadStrategy();

        strategy.buildRoute("Saltillo", "Cuernavaca");

    }
}






























