
import java.util.ArrayList;
import java.util.Collections;

class Assignment {

    public static void isMonotonic(ArrayList<Integer> list) {
        boolean inc = true;
        boolean dcs = true;

        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) < list.get(i + 1)) {
                dcs = false;
            }

            if (list.get(i) > list.get(i + 1)) {
                inc = false;
            }
        }

        System.out.println(inc || dcs);
    }

    public static void findLonely(ArrayList<Integer> list) {
        Collections.sort(list);
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 1; i < list.size() - 1; i++) {
            if (list.get(i - 1) + 1 < list.get(i) && list.get(i) + 1 < list.get(i + 1)) {
                ans.add(list.get(i));
            }
        }

        if (list.size() == 1) {
            ans.add(list.get(0));
        }

        if (list.size() > 1) {
            if (list.get(0) + 1 < list.get(1)) {
                ans.add(list.get(0));
            }

            if (list.get(list.size() - 2) + 1 < list.get(list.size() - 1)) {
                ans.add(list.get(list.size() - 1));
            }
        }

        System.out.println("ans = " + ans);
    }

    public static void mostFrequent(ArrayList<Integer> nums, int key) {
        int result[] = new int[1000];

        for (int i = 0; i < nums.size() - 1; i++) {
            if (nums.get(i) == key) {
                result[nums.get(i + 1)]++;
            }
        }

        int max = Integer.MIN_VALUE;
        int ans = 0;

        for (int i = 0; i < 1000; i++) {
            if (result[i] > max) {
                max = result[i];
                ans = i;
            }
        }

        System.out.println(ans);
    }

    // iterative approach
    public static void beautifulArray(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(1);

        for (int i = 2; i <= n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            for (Integer e : ans) {
                if (e * 2 <= n) {
                    temp.add(2 * e);
                }
            }

            for (Integer e : ans) {
                if (e * 2 - 1 <= n) {
                    temp.add(2 * e - 1);
                }
            }

            ans = temp;
        }

        System.out.println(ans);
    }

    // divide and conquer approach
    public static ArrayList<Integer> beautifullArray(int n) {
        ArrayList<Integer> res = new ArrayList<>();
        divideAndConque(1, 1, res, n);

        return res;
    }

    public static void divideAndConque(int start, int increment, ArrayList<Integer> res, int n) {
        if (start + increment > n) {
            res.add(start);
            return;
        }

        divideAndConque(start, 2 * increment, res, n);
        divideAndConque(start + increment, 2 * increment, res, n);
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(100);
        list.add(200);
        list.add(1);
        list.add(100);
        list.add(1);
        list.add(100);

        // isMonotonic(list);
        // findLonely(list);
        // mostFrequent(list, 1);
        // beautifulArray(5);
        System.out.println(beautifullArray(5));
    }
}
