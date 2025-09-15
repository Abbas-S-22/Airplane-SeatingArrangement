import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int seat = sc.nextInt();

        if (seat < 1 || seat > 200) {
            System.out.println("Invalid seat");
            return;
        }

        int row = (seat - 1) / 10 + 1;
        int pos = (seat - 1) % 10 + 1;  // passenger position in that row

        int col = 0;
        String type = "";

        switch (pos) {
            case 1: col = 1; type = "Window"; break;
            case 2: col = 10; type = "Window"; break;
            case 3: col = 3; type = "Adjacent"; break;
            case 4: col = 4; type = "Adjacent"; break;
            case 5: col = 7; type = "Adjacent"; break;
            case 6: col = 8; type = "Adjacent"; break;
            case 7: col = 2; type = "Middle"; break;
            case 8: col = 5; type = "Middle"; break;
            case 9: col = 6; type = "Middle"; break;
            case 10: col = 9; type = "Middle"; break;
        }

        System.out.println("Row: " + row + " Column: " + col + " Type: " + type);
    }
}
