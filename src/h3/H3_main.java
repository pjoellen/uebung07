
package h3;

public class H3_main {
    public static void main(String[] args) {
        
        Mensch mensch = new Mensch();
        
        mensch.setName("Fred");
        mensch.setGebJahr(1050); 
        mensch.setAlter();        
        
        System.out.println("alter: " + mensch.getAlter());
    }
}
