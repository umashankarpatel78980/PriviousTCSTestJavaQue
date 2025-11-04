public class alpha {
    public static int linearSearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int largestElement(int arr[]) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int smallestElement(int arr[]) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int binarySearch(int arr[], int key) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
                ;
            }
        }
        return -1;
    }

    public static void reverseArray(int arr[]) {
        int start = 0, end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.print("reverse array : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void pairs(int arr[]) {
        System.out.print("pairs of elements : ");
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.print("(" + arr[i] + "," + arr[j] + ") ");
                count++;
            }
            System.out.println();
        }
        System.out.println("total pairs : " + count);
    }

    public static void subArrays(int arr[]) {
        System.out.print("sub arrays : ");
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k < j; k++) {
                    System.out.print(arr[k] + " ");
                    count++;
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("total subarray : " + count);
    }

    public static void maxsubArraysSum(int arr[]) {
        System.out.print("sub arrays : ");
        int maxsum = 0;
        int sum = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i; j < arr.length; j++) {
                sum = 0;
                for (int k = i; k < j; k++) {
                    sum = sum + arr[k];
                }
                System.out.print(sum + " ");
                if (sum > maxsum)
                    maxsum = sum;
            }
            System.out.println();
        }
        System.out.println("max sum subarray : " + maxsum);
    }

    public static void prifixsubArraysSum(int arr[]) {
        int sum = 0;
        int maxsum = Integer.MIN_VALUE;
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                sum = i == 0 ? prefix[j] : prefix[j] - prefix[i];
                if (sum > maxsum)
                    maxsum = sum;
            }
        }
        System.out.println("prifix array sum : " + maxsum);
    }

    public static void kadansAlgorithm(int brr[]) {
        int ms = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < brr.length; i++) {
            sum = sum + brr[i];
            if (sum < 0) {
                sum = 0;
            }
            ms = Math.max(sum, ms);
        }
        System.out.println("max subarray sum : " + ms);
    }

    public static int trappingRainwater(int[] crr) {
        int n = crr.length;
        if (n == 0)
            return 0;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        int water = 0;
        leftMax[0] = crr[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], crr[i]);
        }
        rightMax[n - 1] = crr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], crr[i]);
        }
        for (int i = 0; i < n; i++) {
            water += Math.min(leftMax[i], rightMax[i]) - crr[i];
        }
        return water;
    }

    public static int buyAndSellStocks(int arr[]) {
        int buyprice = Integer.MAX_VALUE;
        int maxprofit = 0;
        for (int i = 0; i < arr.length; i++) {
            if (buyprice < arr[i]) {
                int profit = arr[i] - buyprice;
                maxprofit = Math.max(maxprofit, profit);
            } else {
                buyprice = arr[i];
            }
        }
        return maxprofit;
    }

    public static void bubbleSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    //     System.out.println();
    //     for (int i = 0; i < arr.length - 1; i++) {
    //         for (int j = i + 1; j < arr.length; j++) {
    //             if (arr[i] < arr[j]) {
    //                 int temp = arr[i];
    //                 arr[i] = arr[j];
    //                 arr[j] = temp;
    //             }
    //         }
    //     }
    //     for (int i = 0; i < arr.length; i++) {
    //         System.out.print(arr[i] + " ");
    //     }
    //     System.out.println();
     }

    public static void selectionSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[min] > arr[j]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void insertionSort(int[] arr) {
        for(int i=1;i<arr.length;i++){
            int curr=arr[i];
            int prev=i-1;
            while(prev>=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 8, 10, 12, 14, 16 };
        int key = 10;
        int result = linearSearch(arr, key);
        System.out.println("linear search index of " + key + " is :" + result);
        int result1 = largestElement(arr);
        System.out.println("largest element is : " + result1);
        int result2 = smallestElement(arr);
        System.out.println("smallest element is : " + result2);
        int result3 = binarySearch(arr, key);
        System.out.println("binary search index of " + key + " is :" + result3);
        reverseArray(arr);
        pairs(arr);
        subArrays(arr);
        maxsubArraysSum(arr);
        prifixsubArraysSum(arr);
        int brr[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        kadansAlgorithm(brr);
        int crr[] = { 4, 2, 0, 6, 3, 2, 5 };
        int water = trappingRainwater(crr);
        System.out.println("traping water : " + water);
        int drr[] = { 7, 1, 5, 3, 6, 4 };
        int profit = buyAndSellStocks(drr);
        System.out.println("profit : " + profit);
        int err[] = { 5, 4, 1, 3, 2 };
        bubbleSort(err);
        selectionSort(err);
        insertionSort(err);
    }
}
