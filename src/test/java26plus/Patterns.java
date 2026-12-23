public class Patterns {
 static String testByte(byte x) { return "" + (x instanceof byte) + (x instanceof short) + (x instanceof char) + (x instanceof int) + (x instanceof long) + (x instanceof float) + (x instanceof double); }
 static String testShort(short x) { return "" + (x instanceof byte) + (x instanceof short) + (x instanceof char) + (x instanceof int) + (x instanceof long) + (x instanceof float) + (x instanceof double); }
 static String testChar(char x) { return "" + (x instanceof byte) + (x instanceof short) + (x instanceof char) + (x instanceof int) + (x instanceof long) + (x instanceof float) + (x instanceof double); }
 static String testInt(int x) { return "" + (x instanceof byte) + (x instanceof short) + (x instanceof char) + (x instanceof int) + (x instanceof long) + (x instanceof float) + (x instanceof double); }
 static String testLong(long x) { return "" + (x instanceof byte) + (x instanceof short) + (x instanceof char) + (x instanceof int) + (x instanceof long) + (x instanceof float) + (x instanceof double); }
 static String testFloat(float x) { return "" + (x instanceof byte) + (x instanceof short) + (x instanceof char) + (x instanceof int) + (x instanceof long) + (x instanceof float) + (x instanceof double); }
 static String testDouble(double x) { return "" + (x instanceof byte) + (x instanceof short) + (x instanceof char) + (x instanceof int) + (x instanceof long) + (x instanceof float) + (x instanceof double); }
 record Pair(R left, R right) {}
 static int nested(Object x) { return x instanceof Pair(R(int a), R(int b)) ? a + b : -1; }
 static int calls;
 static Object select(Object x) { calls++; return x; }
 static boolean guard(int x) { calls++; return x > 0; }
 static int guarded(Object x) {
     return switch (select(x)) {
         case int i when guard(i) -> i;
         case int i when guard(-i) -> -i;
         default -> 0;
     };
 }
 static int narrow(long x){return x instanceof int i ? i : -1;}
 static int choose(long x){return switch(x){case 4L -> 1; default -> 0;};}
 static int floats(double x){return switch(x){case -0.0 -> 1; case 0.0 -> 2;default -> 0;};}
 static int single(float x){return switch(x){case 1.5f -> 2; default -> 0;};}
 static int bool(boolean x){return switch(x){case true -> 1; case false -> 0;};}
 static int boxed(Object x){return switch(x){case int i when i>0 -> i;case null -> -1;default -> 0;};}
 record R(long a){}
 static int rec(Object x){return x instanceof R(int a) ? a : -1;}
}
