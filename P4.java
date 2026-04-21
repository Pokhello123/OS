import java.util.Scanner;
public class P4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of disk requests: ");
        int n = sc.nextInt();
        int[] req = new int[n];
        
        System.out.println("Enter disk requests:");
        for (int i = 0; i < n; i++) {
            req[i] = sc.nextInt();
        }
        
        System.out.print("Enter initial head position: ");
        int head = sc.nextInt();
        int seek = 0;
        
        System.out.println("\nFCFS Order:");
        for (int i = 0; i < n; i++) {
            System.out.print(head + "->" + req[i] + " ");
            seek += Math.abs(req[i] - head);
            head = req[i];
        }
        
        System.out.println("\nTotal Seek Time (FCFS): " + seek);
        sc.close();
    }
}