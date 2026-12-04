class Solution {
    public int[] findPeakGrid(int[][] arr) {
        int n = arr.length; // length of row
        int m = arr[0].length; // length of column
        int start = 0;
        int end = m - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int row = maxIndex(arr, n, m, mid);
            int left = mid - 1 >= 0 ? arr[row][mid - 1] : -1;
            int right = mid + 1 < m ? arr[row][mid + 1] : -1;

            if (arr[row][mid] > left && (arr[row][mid] > right)) {
                return new int[] { row, mid };
            } else if (left > arr[row][mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return new int[] { -1, -1 };
    }

    public int maxIndex(int[][] arr, int n, int m, int mid) {
        int max = Integer.MIN_VALUE;
        int index = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i][mid] > max) {
                max = arr[i][mid];
                index = i;
            }
        }
        return index;
    }
}
