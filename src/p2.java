import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;
public class p2 {
    public static void main(String [] args){
        String[] w = {
                "BORROW",
                "QUIET",
                "CHOOSE",
                "SMILE",
                "SPEND"
        };
        String[] wf = {
                "To take something from someone and return it later",
                "Making little or no noise",
                "To select one option",
                "To show happiness on your face",
                "To use money or time"
        };

        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        int o1=0;
        while (o1==0){
            System.out.println("1.New game"+ "\n2.Exit");
            System.out.print("Choose option: ");
            int o= sc.nextInt();
            if (o==1){
                int rw=r.nextInt(5);
                char [] hw = new char [w[rw].length()];
                Arrays.fill(hw, '_');
                System.out.println("\nHint for you: ");
                System.out.println(wf[rw]);
                int o2=0;
                int p = 0;
                int a =6;
                while (o2==0){

                    System.out.print("\nWord: ");
                    for (int i =0;i<hw.length;i++)
                        System.out.print(hw[i]);
                    System.out.print("\nGuess (A-Z) : ");
                    char g = sc.next().toUpperCase().charAt(0);
                    boolean ap= false;
                    for (int i =0;i<hw.length;i++){
                        if(w[rw].charAt(i)==g&&!(hw[i]==g)){
                            hw[i]=g;
                            p+=10;
                            ap=true;
                        }
                    }
                    if(!ap){
                        a--;
                        System.out.println("Attempts left: "+a);
                    }
                    System.out.println("Score: "+p);
                    boolean h = false;
                    for(char l:hw){
                        if(l=='_'){
                            h=true;
                            break;
                        }
                    }
                    if(!h||a==0)
                        o2=1;

                }
                if (a==0)
                    System.out.println("\nFAIL!");

                else
                    System.out.println("\nYOU WIN !!!");
                System.out.print("Word: "+w[rw]);

                System.out.println("\nScore: "+p);
                System.out.println("Attempts left: "+a);
                System.out.println();

            }else if(o==2){
                System.out.println("GOOD BYE!!!");
                o1=1;}
            else
                System.out.println("Invalid option!"+ "\nTry again");
        }
    }
}
