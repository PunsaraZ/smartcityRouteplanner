public class Road {
    private int fromId;
    private int toId;
    private double distance;

    public Road(int fromId, int toId, double distance) {
        this.fromId = fromId;
        this.toId = toId;
        this.distance = distance;
    }

    public int getToId() { return toId; }

    @Override
    public String toString() {
        return fromId + " -> " + toId + " (" + distance + " km)";
    }
}
