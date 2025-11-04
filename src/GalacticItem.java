public class GalacticItem implements Comparable<GalacticItem> {
    String name;
    double credits;

    public GalacticItem(String name, double credits) {
        this.name = name;
        this.credits = credits;
    }

    @Override
    public int compareTo(GalacticItem other) {
        return Double.compare(other.credits, this.credits);
    }
}
