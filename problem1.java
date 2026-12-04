import java.util.Scanner;

public class problem1 {

    int checkerO() {
        return 1;
    }

    int checkerX() {
        return 1;
    }

    static void deckchecker(String deck[]){

        
        for (int y = 0; y < 3; y++) {
          System.out.println(deck[y]);
        }


        //conditions
        for(int x = 0; x < deck.length; x++){
            for(int y = 0; y<3; y++){
                String value = deck[x].charAt(y);
                
            }
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = sc.nextInt();
        int it = i*3;
        sc.nextLine();
        String xo[] = new String[it];

        for (int x = 0; x < it; x++) {
            xo[x] = sc.nextLine();
        }

        for(int x =0; x<it; x+=3){
            System.out.println("Deck");
            String arraytemp[] = new String[3];
            arraytemp[0] = xo[x];
            arraytemp[1] = xo[x+1];
            arraytemp[2] = xo[x+2];

            deckchecker(arraytemp);
        }

        // for (int y = 0; y < it; y++) {
        //   System.out.println(xo[y]);
        // }

    }
}