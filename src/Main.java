import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<GalacticItem> items = new ArrayList<>();
        items.add(new GalacticItem("Photon Blaster", 1500.0));
        items.add(new GalacticItem("Quantum Shield", 2500.0));
        items.add(new GalacticItem("Plasma Rifle", 1200.0));
        items.add(new GalacticItem("Nano Medkit", 800.0));
        items.add(new GalacticItem("Gravity Boots", 1800.0));

        Collections.sort(items);

        for (GalacticItem item : items) {
            System.out.println(item.name + ": " + item.credits + " credits");
        }
    }
}
