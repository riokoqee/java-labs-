public class ArrayAlgorithms1{
    public ArrayAlgorithms1(){

    }

    public static int guardedLinearSearch(int[] a, int size, int target){
        if (a == null || size < 0 || size >= a.length) return -1;

        a[size] = target;

        int i = 0;
        while(a[i] != target){ i++; };

        if (i < size) {
            return i;
        } else {
            return -1;
        }
    }

    public static void insertionSort(int[] a){
        if (a == null) return;

        for (int i = 1; i < a.length; i++) {
            int temp = a[i];
            int j = i;
            while(j > 0 && a[j - 1] > temp) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = temp;
        }
    }

    public static int iterativeBinarySearch(int[] a, int target){
        if (a == null) return -1;

        int from = 0;
        int to = a.length - 1;

        while(from <= to) {
            int mid = (from + to) / 2;

            if (a[mid] == target) {
                return mid;
            } else if (a[mid] < target) {
                from = mid + 1;
            } else {
                to = mid -1;
            }
        }

        return -1;
    }

    public static int linearSearch(int[] a, int target){
        if (a == null) return -1;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void mergeSort(int[] a){
        if (a == null || a.length < 2) return;

        int mid = a.length / 2;
        int[] left = new int[mid];
        int[] right = new int[a.length - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = a[i];
        }

        for (int i = 0; i < right.length; i++) {
            right[i] = a[mid + i];
        }

        mergeSort(left); mergeSort(right); merge(a, left, right);
    }

    private static void merge(int[] a, int[] left, int[] right){
        int j = 0;
        int i = 0;
        int k = 0;

        while(i < left.length && j < right.length){
            if (left[i] <= right[j]) {
                a[k] = left[i];
                i++;
                k++;
            } else {
                a[k] = right[j];
                j++;
                k++;
            }
        }

        while(i < left.length){
            a[k] = left[i];
            i++;
            k++;
        }

        while(j < right.length){
            a[k] = right[j];
            j++;
            k++;
        }
    }

    public static int recursiveBinarySearch(int[] a, int target){
        if (a == null) return -1;

        return recursiveBinarySearch(a, 0, a.length - 1, target);
    }

    private static int recursiveBinarySearch(int[] a, int from, int to, int target){
        if (from > to) return -1;

        int mid = (from + to) / 2;

        if (a[mid] == target) {
            return mid;
        } else if (a[mid] < target) {
            return recursiveBinarySearch(a, mid + 1, to, target);
        } else {
            return recursiveBinarySearch(a, from, mid - 1, target);
        }
    }

    public static void selectionSort(int[] a){
        if (a == null) return;

        for (int i = 0; i < a.length - 1; i++) {
            int minPos = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minPos]) {
                    minPos = j;
                }
            }
            int temp = a[i];
            a[i] = a[minPos];
            a[minPos] = temp;
        }
    }
}
