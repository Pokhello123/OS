import java.util.*;
public class P7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, head, totalSeek = 0;
        System.out.print("Enter number of requests: ");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter request sequence:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter initial head position: ");
        head = sc.nextInt();
        Arrays.sort(arr);
        System.out.println("\nSCAN Disk Scheduling Order:");
        int tempHead = head;
        for (int i = 0; i < n; i++) {
            if (arr[i] >= tempHead) {
                totalSeek += Math.abs(arr[i] - tempHead);
                tempHead = arr[i];
                System.out.print(tempHead + " ");
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] < tempHead) {
                totalSeek += Math.abs(arr[i] - tempHead);
                tempHead = arr[i];
                System.out.print(tempHead + " ");
            }
        }

        System.out.println("\nTotal Seek Time = " + totalSeek);
    }
}