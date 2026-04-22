package a.com.ux.strategy.Istrategy;

public class FlyStrategy implements RouteStrategy{

    @Override
    public void buildRoute(String origin, String destination) {
        System.out.println("Calculando ruta en aire: " + "origen: "+origin + " destino: "+destination);
    }
}