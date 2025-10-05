public class InsertionSortOptimized {
    private static int binarySearch(int[] arr, int key, int start, int end) {
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (key < arr[mid]) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            int pos = binarySearch(arr, key, 0, j + 1);
            while (j >= pos) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 4, 6, 1, 3};
        System.out.println("Before sorting:");
        printArray(arr);
        insertionSort(arr);
        System.out.println("After sorting:");
        printArray(arr);
    }
    private static void printArray(int[] arr) {
        for (int num : arr)
            System.out.print(num + " ");
        System.out.println();
    }
}
