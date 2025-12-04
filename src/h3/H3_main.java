package h3;

public class H3_main {
    public static void main(String[] args) {
        Mensch m2 = new Mensch();
        m2.setName("Max");
        m2.setGebJahr(7);
        m2.setAlter();
        System.out.println("Name: " + m2.getName());
        System.out.println("Geburtsjahr: " + m2.getGebJahr());
        System.out.println("Alter: " + m2.getAlter());
    }
}