import java.util.Scanner;
public class p3 {
    public static void dMaze(char[][] a){
        for (int k = 0; k < a.length; k++) {
            System.out.print("|");
            for (int l = 0; l < a[k].length; l++) {
                System.out.print(" " + a[k][l] + " ");
            }
            System.out.println("|");
        }
    }
    public static boolean cMove(char[][]a, int r,int c,int o2 ) {
        if(o2==1)
            r--;
        else if(o2==2)
            c--;
        else if (o2==3)
            c++;
        else if (o2==4)
            r++;

        if(r<0||c<0||r>7||c>7){
            return false;
        }
        else if (a[r][c] != '#') {
            return true;
        }
        return false;
    }
    public static void move(char[][] a, int r,int c){
        for (int k = 0; k < a.length; k++) {
            for (int l = 0; l < a[k].length; l++) {
                if(a[k][l]=='P')
                    a[k][l]='.';
                if (k==r&&l==c)
                    a[k][l]='P';
            }
        }
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        boolean exit1=true;
        while (exit1){
            int r=0,c=0; int count=0; boolean f = false ;
            System.out.print("1.New game"+"\n2.Exit\nChoose option: ");
            int o = sc.nextInt();
            if (o==1){
                char[][] maze = {
                        {'P', '.', '#', '.', '.', '.', '#', '.'},
                        {'#', '.', '#', '.', '#', '.', '#', '.'},
                        {'.', '.', '.', '.', '#', '.', '.', '.'},
                        {'.', '#', '#', '.', '.', '.', '#', '.'},
                        {'.', '.', '.', '#', '#', '.', '#', '.'},
                        {'#', '#', '.', '.', '.', '.', '.', '.'},
                        {'.', '.', '.', '#', '.', '#', '#', '.'},
                        {'#', '.', '.', '.', '.', '.', '.', 'E'}

                };
                boolean exit2=true;
                while(exit2){
                    dMaze(maze);
                    System.out.print("      1.Up\n2.Left  3.Right\n     4.Down\n5.Exit\nChoose option: ");
                    int o2 = sc.nextInt();
                    if(cMove(maze,r,c,o2)&&o2<=4&&o2>=1) {
                        if (o2 == 1) {
                            r--;
                            count++;
                        } else if (o2 == 2) {
                            c--;
                            count++;
                        } else if (o2 == 3){
                            c++;
                            count++;
                        } else if (o2==4) {
                            r++;
                            count++;
                        }
                        for (int k = 0; k < maze.length; k++) {
                            for (int l = 0; l < maze[k].length; l++) {
                                if(maze[r][c]=='E') {
                                    exit2 = false;
                                    //count++;
                                    f=true;
                                }
                            }
                        }
                        move(maze,r,c);
                    }
                    else if(o2==5)
                        exit2=false;
                    else
                        System.out.println("Invalid option\nTry again!");
                }
            }
            else if (o==2)
                exit1=false;
            else
                System.out.println("Invalid input\nTry again!");

            if(f){
                System.out.println("YOU WIN!!!");
                count++;
            }else
                System.out.println("FAIL!");
            System.out.println("Moves: "+count);

        }
    }
}
