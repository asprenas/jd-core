public record Plain(int n) { public static void main(String[] args){System.out.println(new Plain(5).plus());} public int plus(){return n+1;} }
