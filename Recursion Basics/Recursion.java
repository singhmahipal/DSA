
class Recursion {

    public static void printDecNum(int n) {
        if (n <= 0) {
            return;
        }

        System.out.print(n + " ");
        printDecNum(n - 1);
    }

    public static void printIncNum(int n) {
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }
        printIncNum(n - 1);
        System.out.print(n + " ");
    }

    public static int printFact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * printFact(n - 1);
    }

    public static int naturalSum(int n) {
        if (n == 1) {
            return 1;
        }
        return n + naturalSum(n - 1);
    }

    public static int printFibonacci(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        return printFibonacci(n - 1) + printFibonacci(n - 2);
    }

    public static boolean isSorted(int arr[], int i) {
        if (i == arr.length - 1) {
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        return isSorted(arr, i + 1);
    }

    public static int find1stOccurrence(int arr[], int key, int i) {
        if (i == arr.length) {
            return -1;
        }

        if (arr[i] == key) {
            return i;
        }

        return find1stOccurrence(arr, key, i + 1);
    }

    public static int findLastOccurence(int arr[], int key, int i) {
        if (i == -1) {
            return -1;
        }

        if (arr[i] == key) {
            return i;
        }

        return findLastOccurence(arr, key, i - 1);
    }

    public static int pow(int x, int n) {
        if (n == 0) {
            return 1;
        }

        return x * pow(x, n - 1);
    }

    public static int optimisedPow(int x, int n) { //O(logn)
        if (n == 0) {
            return 1;
        }

        // int halfPowSq = optimisedPow(x, n/2)*optimisedPow(x,n/2); O(n)
        int halfPow = optimisedPow(x, n / 2);
        int halfPowSq = halfPow * halfPow;

        if (n % 2 != 0) {
            halfPowSq = x * halfPowSq;
        }

        return halfPowSq;
    }

    public static int tilingProblem(int n) {
        //base case
        if (n == 0 || n == 1) {
            return 1;
        }

        //vertical choice
        int fnm1 = tilingProblem(n - 1);

        //horizontal choice
        int fnm2 = tilingProblem(n - 2);

        int totWays = fnm1 + fnm2;
        return totWays;
    }

    public static String removeDuplicate(String str, boolean map[], int i, StringBuilder newStr) {
        if (i == str.length()) {
            return "";
        }

        char ch = str.charAt(i);
        if (map[ch - 'a'] == true) {
            removeDuplicate(str, map, i + 1, newStr);
        } else {
            map[ch - 'a'] = true;
            removeDuplicate(str, map, i + 1, newStr.append(ch));
        }

        return newStr.toString();
    }

    public static int friendsPairing(int n) {
        if (n == 1 || n == 2) {
            return n;
        }

        //single
        int fnm1 = friendsPairing(n - 1);

        //pair
        int fnm2 = friendsPairing(n - 2);
        int pairWays = (n - 1) * fnm2;

        //totWays
        int totWays = fnm1 + pairWays;

        return totWays;
    }

    public static void printBinString(int n, int lastDigit, String str) {
        // base case
        if (n == 0) {
            System.out.println(str);
            return;
        }

        // if (lastDigit == 0) {
        //     printBinString(n-1, 0, str + "0");
        //     printBinString(n-1, 1, str + "1");
        // } else {
        //     printBinString(n-1, 0, str + "0");
        // }
        printBinString(n - 1, 0, str + "0");
        if (lastDigit == 0) {
            printBinString(n - 1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        // printDecNum(10);
        // printIncNum(10);
        // System.out.println(printFact(4));
        // System.out.println("sum = " + naturalSum(6));
        // System.out.println(printFibonacci(9));
        // int num[] = {1, 1, 1, 1, 2};
        // System.out.println(isSorted(num, 0));

        // System.out.println("1st occured at idx " + find1stOccurrence(num, 1, 0));
        // System.out.println("last occured at idx " + findLastOccurence(num, 1, num.length - 1));
        // System.out.println("pow = "+ pow(2, 10));
        // System.out.println("pow = "+ optimisedPow(2, 5));
        // System.out.println("total ways = " + tilingProblem(4));
        // System.out.println(removeDuplicate("str", new boolean[26], 0, new StringBuilder("")));
        // System.out.println("total ways = " + friendsPairing(4));
        printBinString(3, 0, "");
    }
}
