import java.util.Scanner;
public class P3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n];
        int[] rt = new int[n];
        int[] wt = new int[n];
        int[] tat = new int[n];
        
        System.out.println("Enter Burst Time:");
        for (int i = 0; i < n; i++) {
            System.out.print("P" + (i + 1) + ": ");
            bt[i] = sc.nextInt();
            rt[i] = bt[i];
        }
        
        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();
        int time = 0;
        
        while (true) {
            boolean done = true;
            for (int i = 0; i < n; i++) {
                if (rt[i] > 0) {
                    done = false;
                    if (rt[i] > tq) {
                        time += tq;
                        rt[i] -= tq;
                    } else {
                        time += rt[i];
                        wt[i] = time - bt[i];
                        rt[i] = 0;
                    }
                }
            }
            if (done == true) break;
        }
        
        double avgWT = 0, avgTAT = 0;
        System.out.println("\nProcess BurstTime WaitingTime TurnaroundTime");
        for (int i = 0; i < n; i++) {
            tat[i] = bt[i] + wt[i];
            System.out.println("P" + (i + 1) + "\t\t" + bt[i] + "\t\t" + wt[i] + "\t\t" + tat[i]);
            avgWT += wt[i];
            avgTAT += tat[i];
        }
        
        System.out.println("\nAverage Waiting Time = " + (avgWT / n));
        System.out.println("Average Turnaround Time = " + (avgTAT / n));
        sc.close();
    }
}