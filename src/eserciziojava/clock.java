
package eserciziojava;

public class clock {

    public int currentTime = 0;

    public void displayPartOfDay() {

        if (currentTime < 0 || currentTime > 2359 || currentTime % 100 >= 60) {
            System.out.println("Orario inesistente");

        } else if (currentTime >= 600 && currentTime <= 1159) {
            System.out.println("Mattina");

        } else if (currentTime >= 1200 && currentTime <= 1759) {
            System.out.println("Pomeriggio");

        } else if (currentTime >= 1800 && currentTime <= 2259) {
            System.out.println("Sera");

        } else {
            System.out.println("Notte");
        }
    }
}
