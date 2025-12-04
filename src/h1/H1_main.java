package h1;

public class H1_main {
    public static void main(String[] args) {
        Zahl z1 = new Zahl();
        z1.num = 1;
        z1.setEven();
        z1.setSmall();
        z1.setPositive();
        System.out.println("num=-16 -> even=" + z1.even + ", small=" + z1.small + ", positive=" + z1.positive);
   }
}
