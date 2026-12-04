
import java.util.Arrays;

class ArraySorting {
    public static void main(String[] args) {
        int arr[] = {50, 20, 40, 10, 30};

        System.out.println("Before Sorting:");
        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr);

        System.out.println("After Sorting:");
        System.out.println(Arrays.toString(arr));
    }
}
