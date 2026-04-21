import java.util.Scanner;
public class P2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter number of processes: ");
        n = sc.nextInt();
        
        int[] bt = new int[n];
        int[] wt = new int[n];
        int[] tat = new int[n];
        
        System.out.println("Enter Burst Time:");
        for (int i = 0; i < n; i++) {
            System.out.print("P" + (i + 1) + ": ");
            bt[i] = sc.nextInt();
        }
        
        wt[0] = 0;
        for (int i = 1; i < n; i++) {
            wt[i] = wt[i - 1] + bt[i - 1];
        }
        
        for (int i = 0; i < n; i++) {
            tat[i] = wt[i] + bt[i];
        }
        
        double avgWT = 0, avgTAT = 0;
        System.out.println("\nProcess BurstTime WaitingTime TurnaroundTime");
        for (int i = 0; i < n; i++) {
            System.out.println("p" + (i + 1) + "\t\t" + bt[i] + "\t\t" + wt[i] + "\t\t" + tat[i]);
            avgWT += wt[i];
            avgTAT += tat[i];
        }
        
        System.out.println("\nAverage Waiting Time: " + (avgWT / n));
        System.out.println("Average Turnaround Time: " + (avgTAT / n));
        sc.close();
    }
}