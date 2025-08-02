import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();

        while(t-->0){
            int count=0;
            int []members=new int[4];
            for(int i=0;i<4;i++){
                members[i]=in.nextInt();
            }
            for(int i=0;i<4;i++){
                int timur=members[0];
                if(timur<members[i]){
                    count++;
                }
            }
            System.out.println(count);
        }
    }
}