class Identity {
    public static void main(String[] args) {
        System.out.println(new Point(3).y);
        System.out.println(new Point(3) == new Point(3, 5));
        try {
            new Point(-1);
            throw new AssertionError();
        } catch (IllegalArgumentException expected) {
            System.out.println("negative");
        }
        System.out.println(new Point(3) == new Point(3));
        System.out.println(new Point.Nested() == new Point.Nested());
    }
}
