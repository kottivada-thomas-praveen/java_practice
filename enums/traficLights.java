package enums;

/**
 * traficLight
 */
public enum traficLights {

    RED,
    YELLOW,
    GREEN,
}

class traficLight{
    public static void main(String[] args) {
        traficLights[] ts = traficLights.values();

        traficLights signal = traficLights.RED;
        System.out.println(signal.name());
        System.out.println("Current signal : "+signal);

        // for(traficLights t : ts){
        //     System.out.println(t);
        // }

    }
}