import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String[] frukter = { "apple", "banan", "mango", "persika" };
        Scanner tangentbord = new Scanner(System.in);

        int points = 0;
        int tries = 3;

        for (int i = 0; i < tries; i++) {
            System.out.println("Gissa på frukten");

            String gissning;
            if (tangentbord.hasNext()) {
                gissning = tangentbord.next();
            } else {
                System.out.println("Skriv bara bokstäver inte nummer!");
                tangentbord.next();
                i--;
                continue;
            }

            boolean ratt = false;
            for (String frukt : frukter) {
                if (gissning.equalsIgnoreCase(frukt)) {
                    System.out.println("Rätt!");
                    points++;
                    ratt = true;
                    break;
                }
            }
            if (!ratt) {
                System.out.println("Fel!");
            }
        }
        System.out.println("Du fick " + points + "/" + tries + " poäng!");
        tangentbord.close();

    }
}
