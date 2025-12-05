package h1;

public class Zahl {

    public boolean even;
    public boolean small;
    public boolean positive;
    public int num = 8;

    public void setEven() {
        if (Math.abs(num) % 2 == 0) {
            even = true;
        } else {
            even = false;
        }
    }

    public void setPositive() {
        positive = (num > 0);
    }

    public void setSmall() {
  
        small = (num < 100);
    }
    
}
