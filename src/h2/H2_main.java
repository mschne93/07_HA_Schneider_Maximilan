package h2;
import java.util.Arrays;

public class H2_main {
    public static int[] change(int[] a, int[] b, int start, int end) {

        if (end <= start) {
            return new int[0];
        }

        if (Arrays.compare(a, b) != 0) {
            return Arrays.copyOf(a, a.length);
        }

        int[] sorted = Arrays.copyOf(a, a.length);
        Arrays.sort(sorted);

        return Arrays.copyOfRange(sorted, start, end);
    }

    public static void main(String[] args) {
        int[] res1 = change(new int[]{2,7,1,9}, new int[]{5,6,7}, 2, 4);
        System.out.println("change([2,7,1,9],[5,6,7],2,4) -> " + Arrays.toString(res1));

        int[] res2 = change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 2, 4);
        System.out.println("change([2,7,1,9],[2,7,1,9],2,4) -> " + Arrays.toString(res2));

        int[] res3 = change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 3, 2);
        System.out.println("change([2,7,1,9],[2,7,1,9],3,2) -> " + Arrays.toString(res3));
    }
}
