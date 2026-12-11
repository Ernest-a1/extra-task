import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;
public class p1 {
    public static void pb(char[][] b) {
        for (int k = 0; k < b.length; k++) {
            System.out.print("|");
            for (int l = 0; l < b[k].length; l++) {
                System.out.print(" " + b[k][l] + " ");
            }
            System.out.println("|");
        }
    }


    public static void main(String[] args) {
        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        boolean exit = true;
        int cmiss = 0, umiss = 0;
        int chit = 0, uhit = 0;

        char[][] b = new char[5][5];
        for (char[] row : b) {
            Arrays.fill(row, '~');
        }
        while (exit) {
            System.out.println("------------");
            System.out.println("1. New game" + "\n2.Exit");
            System.out.println("------------");
            System.out.print("Choose option: ");
            int o1 = sc.nextInt();
            if (o1 == 1) {
                int y1 = 0;
                while (y1 == 0) {
                    System.out.println("Set your board");
                    System.out.println();
                    char[][] b1 = new char[5][5];
                    for (char[] row : b1) {
                        Arrays.fill(row, '~');
                    }
                    for (int i = 0; i < b1.length; i++) {
                        System.out.print("|");
                        for (int j = 0; j < b1[i].length; j++) {
                            System.out.print(" " + b1[i][j] + " ");
                        }
                        System.out.println("|");
                    }
                    for (int i = 1; i <= 5; i++) {
                        int row = 0;
                        int collum = 0;
                        for (int j = 0; j < 1; j++) {
                            System.out.println("\nPLACE SHIPS " + i);
                            System.out.println("Example: 1 2  <--- Row 1, Collum 2");
                            System.out.print("Enter  Row and Collum: ");
                            row = sc.nextInt();
                            collum = sc.nextInt();
                            if (row > 4 || collum > 4) {
                                System.out.println("Row and collum must be between 0-4.");
                                System.out.println("Try again!");
                                j--;
                            }
                        }
                        if (b1[row][collum] == 'S') {
                            System.out.println("There already have ship");
                            System.out.println("Try again!");
                            i--;
                        }
                        b1[row][collum] = 'S';
                    }
                    for (int i = 0; i < b1.length; i++) {
                        System.out.print("|");
                        for (int j = 0; j < b1[i].length; j++) {
                            System.out.print(" " + b1[i][j] + " ");
                        }
                        System.out.println("|");
                    }
                    int y3 = 0;
                    while (y3 == 0) {
                        System.out.println("\n1.START");
                        System.out.println("2.Clear board");
                        System.out.println("3.EXIT");
                        System.out.print("\nChoose option: ");
                        int y = sc.nextInt();

                        if (y == 1) {
                            char[][] b2 = new char[5][5];
                            for (char[] row : b2) {
                                Arrays.fill(row, '~');
                            }
                            int placed = 0;
                            while (placed < 5) {
                                int j = r.nextInt(5);
                                int p = r.nextInt(5);
                                if (b2[j][p] != 'S') {
                                    b2[j][p] = 'S';
                                    placed++;
                                }
                            }
                            int y4 = 0;
                            while (y4 == 0) {

                                int q = 0;
                                int w = 0;
                                for (int i = 0; i < 1; i++) {
                                    q = r.nextInt(5);
                                    w = r.nextInt(5);
                                    if (b1[q][w] == 'O' || b1[q][w] == 'X')
                                        i--;
                                }
                                System.out.println("Computer Shot Row: " + q + " Collum: " + w);
                                if (b1[q][w] == 'S') {
                                    System.out.println("Hit!");
                                    b1[q][w] = 'X';
                                    chit++;
                                } else if (b1[q][w] == '~') {
                                    System.out.println("Miss!");
                                    b1[q][w] = 'O';
                                    cmiss++;
                                }
                                System.out.println("Your board:");
                                pb(b1);
                                int f = 0;
                                int g = 0;
                                for (int i = 0; i < 1; i++) {
                                    System.out.print("Your shot: ");
                                    f = sc.nextInt();
                                    g = sc.nextInt();
                                    if (f > 4 || g > 4) {
                                        System.out.println("Row and collum must be between 0-4.");
                                        System.out.println("Try again!");
                                        i--;
                                    }
                                }
                                if (b2[f][g] == 'S') {
                                    System.out.println("Hit!");
                                    b2[f][g] = 'X';
                                    b[f][g] = 'X';
                                    uhit++;
                                } else if (b2[f][g] == '~' || b2[f][g] == 'O') {
                                    System.out.println("Miss!");
                                    b2[f][g] = 'O';
                                    b[f][g] = 'O';
                                    umiss++;
                                }
                                System.out.println("Computer board:");
                                pb(b);
                                int s1 = 0;
                                for (int k = 0; k < b1.length; k++) {
                                    for (int l = 0; l < b1[k].length; l++) {
                                        if (b1[k][l] == 'S')
                                            s1++;
                                    }
                                }
                                int s2 = 0;
                                for (int k = 0; k < b1.length; k++) {
                                    for (int l = 0; l < b1[k].length; l++) {
                                        if (b2[k][l] == 'S')
                                            s2++;
                                    }
                                }
                                if (s1 == 0 && s2 == 0) {
                                    System.out.println("DRAW!");
                                    y4 = 1;
                                } else if (s1 == 0) {
                                    System.out.println("Computer win!");
                                    y4 = 1;
                                } else if (s2 == 0) {
                                    System.out.println("You win!!!");
                                    y4 = 1;
                                }
                            }
                            System.out.println("\nYour board:");
                            pb(b1);
                            System.out.println("Computer board: ");
                            pb(b2);
                            System.out.println("---------------");
                            System.out.println("YOU:");
                            System.out.println("Count of shot: " + (uhit + umiss));
                            System.out.println("Hit: " + uhit + " times");
                            System.out.println("Miss: " + umiss + " times");
                            System.out.println("--------------");
                            System.out.println();
                            System.out.println("---------------");
                            System.out.println("Computer:");
                            System.out.println("Count of shot: " + (chit + cmiss));
                            System.out.println("Hit: " + chit + " times");
                            System.out.println("miss: " + cmiss + " times");
                            System.out.println("--------------");
                            cmiss = 0;
                            umiss = 0;
                            chit = 0;
                            uhit = 0;

                            for (char[] row : b) {
                                Arrays.fill(row, '~');
                            }

                        } else if (y == 2) {
                            for (char[] row : b1) {
                                Arrays.fill(row, '~');
                            }
                            break;
                        } else if (y == 3) {
                            y1 = 1;
                            y3 = 1;
                        } else
                            System.out.println("Invalid input!");
                    }
                }
            } else if (o1 == 2) {
                System.out.println("GOOD BYE!!!");
                exit = false;
            } else
                System.out.println("Invalid input!");
        }
    }
}

