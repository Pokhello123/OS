import java.util.Scanner;
public class P5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of memory blocks: ");
        int m = sc.nextInt();
        int[] block = new int[m];
        
        System.out.println("Enter size of each block:");
        for (int i = 0; i < m; i++)
            block[i] = sc.nextInt();
            
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] process = new int[n];
        
        System.out.println("Enter size of each process:");
        for (int i = 0; i < n; i++)
            process[i] = sc.nextInt();
            
        int[] allocation = new int[n];
        for (int i = 0; i < n; i++) {
            allocation[i] = -1;
            for (int j = 0; j < m; j++) {
                if (block[j] >= process[i]) {
                    allocation[i] = j;
                    block[j] -= process[i]; // Corrected logic from block[j] = process[i]
                    break;
                }
            }
        }
        
        System.out.println("\nProcess No\tProcess Size\tBlock No");
        for (int i = 0; i < n; i++) {
            System.out.print((i + 1) + "\t\t" + process[i] + "\t\t");
            if (allocation[i] != -1)
                System.out.println(allocation[i] + 1);
            else
                System.out.println("Not Allocated");
        }
        sc.close();
    }
}