import java.util.*;

public class P6 {
    public static void main(String[] args) {
        int pages[] = {7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2};
        int frames = 3;

        int[] memory = new int[frames];
        Arrays.fill(memory, -1);

        int pageFaults = 0;
        int index = 0;

        System.out.println("Page\tFrames\t\tPage Fault");

        for (int i = 0; i < pages.length; i++) {
            boolean found = false;

            for (int j = 0; j < frames; j++) {
                if (memory[j] == pages[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                memory[index] = pages[i];
                index = (index + 1) % frames;
                pageFaults++;

                System.out.print(pages[i] + "\t");
                printFrames(memory);
                System.out.println("\tYes");
            } else {
                System.out.print(pages[i] + "\t");
                printFrames(memory);
                System.out.println("\tNo");
            }
        }

        System.out.println("\nTotal Page Faults = " + pageFaults);
    }

    static void printFrames(int[] memory) {
        for (int i = 0; i < memory.length; i++) {
            if (memory[i] == -1)
                System.out.print("- ");
            else
                System.out.print(memory[i] + " ");
        }
    }
}