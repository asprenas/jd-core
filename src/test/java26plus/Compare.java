class Compare {
    public static void main(String[] args) {
        for (double x : new double[]{-129, 0, 127, 128, 65536, 16777217, -0.0, Double.NaN, Double.POSITIVE_INFINITY}) {
            System.out.println(Patterns.testByte((byte)x));
            System.out.println(Patterns.testShort((short)x));
            System.out.println(Patterns.testChar((char)x));
            System.out.println(Patterns.testInt((int)x));
            System.out.println(Patterns.testLong((long)x));
            System.out.println(Patterns.testFloat((float)x));
            System.out.println(Patterns.testDouble((double)x));
        }
        for (int x : new int[]{1, 0, -2}) {
            System.out.println(Patterns.guarded(x) + "," + Patterns.calls);
            System.out.println(Patterns.nested(new Patterns.Pair(new Patterns.R(x), new Patterns.R(2))));
        }
        for (long x : new long[]{Long.MIN_VALUE, -2147483649L, Integer.MIN_VALUE, 4, Integer.MAX_VALUE, 2147483648L, Long.MAX_VALUE}) {
            System.out.println(Patterns.narrow(x) + "," + Patterns.choose(x) + "," + Patterns.rec(new Patterns.R(x)));
        }
        for (double x : new double[]{-0.0, 0.0, 1.5, Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY}) {
            System.out.println(Patterns.floats(x) + "," + Patterns.single((float)x));
        }
        for (Object x : new Object[]{null, 1, -2, 1L, "s"}) System.out.println(Patterns.boxed(x));
        System.out.println(Patterns.bool(true) + "," + Patterns.bool(false));
    }
}
