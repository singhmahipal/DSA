
import java.util.ArrayList;

class Solution {

    public static void maxSum(ArrayList<Integer> arr) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.size(); i++) {
            max = Math.max(arr.get(i), max);
        }

        System.out.println("max = " + max);
    }

    public static void swap(ArrayList<Integer> arr, int i, int j) {
        int tar = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, tar);
    }

    public static void storeWater(ArrayList<Integer> arr) {
        int maxWater = 0;

        // //brute force
        // for (int i = 0; i < arr.size(); i++) {
        //     for (int j = i + 1; j < arr.size(); j++) {
        //         int height = Math.min(arr.get(i), arr.get(j));
        //         int width = j - i;
        //         int currWater = height * width;
        //         maxWater = Math.max(currWater, maxWater);
        //     }
        // }
        // 2 pointer
        int lp = 0;
        int rp = arr.size() - 1;

        while (lp < rp) {
            int h = Math.min(arr.get(lp), arr.get(rp));
            int w = rp - lp;
            int currWater = h * w;

            maxWater = Math.max(currWater, maxWater);

            if (arr.get(lp) < arr.get(rp)) {
                lp++;
            } else {
                rp--;
            }
        }

        System.out.println("max water = " + maxWater);
    }

    public static boolean pairSum(ArrayList<Integer> arr, int tar) {
        // //brute force
        // for (int i = 0; i < arr.size(); i++) {
        //     for (int j = i+1; j < arr.size(); j++) {
        //         if (arr.get(i) + arr.get(j) == tar) {
        //             return true;
        //         }
        //     }
        // }                   

        //2 pointer
        int lp = 0;
        int rp = arr.size() - 1;

        while (lp < rp) {
            if (arr.get(lp) + arr.get(rp) == tar) {
                return true;
            }

            if (arr.get(lp) + arr.get(rp) > tar) {
                rp--;
            } else {
                lp++;
            }
        }

        return false;
    }

    public static boolean pairSum2(ArrayList<Integer> arr, int tar) {
        int n = arr.size();
        int bp = 0;

        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) > arr.get(i + 1)) {
                bp = i;
                break;
            }
        }

        int lp = bp + 1;
        int rp = bp;

        while (lp != rp) {
            if (arr.get(lp) + arr.get(rp) == tar) {
                return true;
            } else if (arr.get(lp) + arr.get(rp) < tar) {
                lp = (lp + 1) % n;
            } else {
                rp = (n + rp - 1) % n;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        // arr.add(1);
        // arr.add(8);
        // arr.add(2);
        // arr.add(6);
        // arr.add(5);
        // arr.add(4);
        // arr.add(8);
        // arr.add(3);
        // arr.add(7);
        // storeWater(arr);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        arr.add(7);
        arr.add(1);
        arr.add(2);
        arr.add(3);

        System.out.println(pairSum2(arr, 10));
    }
}
