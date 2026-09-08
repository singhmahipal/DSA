class RecursionAssignment {

    static String digits[] = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

    public static void printAllOccurence(int nums[], int i, int key) {
        if (i == nums.length) {
            return;
        }

        if (key == nums[i]) {
            System.out.print(i + " ");
        }
        printAllOccurence(nums, i + 1, key);
    }

    public static void printNumString(int n) {
        if (n == 0) {
            return;
        }
        int lastDigit = n % 10;

        printNumString(n / 10);
        System.out.print(digits[lastDigit] + " ");
    }

    public static int length(String str) {
        if (str.length() == 0) {
            return 0;
        }

        return length(str.substring(1)) + 1;
    }

    public static int countSubStrs(String str, int i, int j, int n) {
        if (n == 1) {
            return 1;
        }
        if (n <= 0) {
            return 0;
        }

        int res = countSubStrs(str, i + 1, j, n - 1)
                + countSubStrs(str, i, j - 1, n - 1)
                - countSubStrs(str, i + 1, j - 1, n - 2);

        if (str.charAt(i) == str.charAt(j)) {
            res++;
        }

        return res;
    }

    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("transfer disk " + n + " from " + src + " to " + dest);
            return;
        }
        // transfer n - 1 disk from src to helper using dest
        towerOfHanoi(n - 1, src, dest, helper);

        //transfer nth disk from src to dest
        System.out.println("transfer disk " + n + " from " + src + " to " + dest);

        //transfer n-1 disk from helper to dest using src
        towerOfHanoi(n - 1, helper, src, dest);
    }

    public static void main(String[] args) {
        // int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        // printAllOccurence(arr, 0, 2);

        // printNumString(2019);
        // System.out.println(length("str"));
        // String str = "ab";
        // int n = str.length();
        // System.out.println("sub str = " + countSubStrs(str, 0, n - 1, n));
        towerOfHanoi(3, "A", "B", "C");
    }
}
