public value class Point extends Base {
    final int x;
    final int y;
    public Point(int x) { this(x, x + 1); }
    public Point(int x, int y) {
        if (x < 0) throw new IllegalArgumentException();
        this.x = x;
        this.y = y;
        super();
    }
    static class Nested {}
}
