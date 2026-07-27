import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int diff = arr[1] - arr[0];
        boolean flag = true;
        for (int i = 2; i < n; i++) {
            if (arr[i] - arr[i - 1] != diff) {
                flag = false;
                break;
            }
        }
        if (flag)
            System.out.println("true");
        else
            System.out.println("false");
    }
}
