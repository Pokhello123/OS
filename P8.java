import java.util.*;
public class P8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        System.out.print("Enter number of resource types: ");
        int m = sc.nextInt();
        int[][] alloc = new int[n][m];
        int[][] max = new int[n][m];
        int[][] need = new int[n][m];
        int[] avail = new int[m];
        System.out.println("Enter Allocation Matrix:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                alloc[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter Max Matrix:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                max[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                need[i][j] = max[i][j] - alloc[i][j];
            }
        }
        System.out.println("Enter Available Resources:");
        for(int i = 0; i < m; i++) {
            avail[i] = sc.nextInt();
        }
        boolean[] finish = new boolean[n];
        int[] safeSeq = new int[n];
        int count = 0;
        while(count < n) {
            boolean found = false;
            for(int i = 0; i < n; i++) {
                if(!finish[i]) {
                    int j;
                    for(j = 0; j < m; j++) {
                        if(need[i][j] > avail[j])
                            break;
                    }
                    if(j == m) {
                        for(int k = 0; k < m; k++) {
                            avail[k] += alloc[i][k];
                        }
                        safeSeq[count++] = i;
                        finish[i] = true;
                        found = true;
                    }
                }
            }
            if(!found) {
                System.out.println("\nSystem is NOT in safe state (Deadlock possible)");
                return;
            }
        }
        System.out.println("\nSystem is in SAFE state");
        System.out.print("Safe Sequence: ");
        for(int i = 0; i < n; i++) {
            System.out.print("P" + safeSeq[i] + " ");
        }
    }
}