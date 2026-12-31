import java.util.Arrays;

public class MS {

    static void mergesort(int arr[], int l, int r) {
        if (l >= r) {
            return;
        }

        int mid = (l + r) / 2;

        mergesort(arr, l, mid);
        mergesort(arr, mid + 1, r);

        merge(arr, l, r, mid);
    }

    static void merge(int arr[], int l, int r, int mid) {

        int temp[] = new int[r - l + 1];

        int i = l;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= r) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= r) {
            temp[k++] = arr[j++];
        }

        for (i = 0; i < temp.length; i++) {
            arr[l + i] = temp[i];
        }
    }

    public static void main(String args[]) {
        int arr[] = {850, 420, 1250, 640, 980, 310, 720, 1500};

        mergesort(arr, 0, arr.length - 1);

        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}   