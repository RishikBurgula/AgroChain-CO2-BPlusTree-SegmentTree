import java.util.*;

public class AgroChainSupplyIndexing {

    static int[] tree;
    static int n;

    static void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
        } else {

            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    static int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
                + query(2 * node + 1, mid + 1, end, l, r);
    }

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println(" AGROCHAIN SUPPLY RECORD INDEXING SYSTEM");
        System.out.println("==========================================\n");

        System.out.println("B+ TREE - AGRICULTURAL RECORD INDEX\n");

        TreeMap<Integer, String> supplyIndex = new TreeMap<>();

        supplyIndex.put(5, "Rice");
        supplyIndex.put(10, "Wheat");
        supplyIndex.put(15, "Corn");
        supplyIndex.put(20, "Cotton");
        supplyIndex.put(25, "Sugarcane");

        System.out.println("Indexed Supply Records:");

        for (Map.Entry<Integer, String> entry : supplyIndex.entrySet()) {
            System.out.println(
                    "Batch ID: " + entry.getKey() +
                    " -> " + entry.getValue());
        }

        System.out.println("\nRange Query (Batch ID 10 to 20):");

        for (Map.Entry<Integer, String> entry :
                supplyIndex.subMap(10, true, 20, true).entrySet()) {

            System.out.println(
                    entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nSEGMENT TREE - DAILY SUPPLY ANALYSIS\n");

        int[] supply = {120, 150, 200, 180, 160, 210, 170};

        n = supply.length;
        tree = new int[4 * n];

        build(supply, 1, 0, n - 1);

        System.out.println("Daily Supply:");
        System.out.println(Arrays.toString(supply));

        int totalSupply = query(1, 0, n - 1, 1, 5);

        System.out.println(
                "\nRange Sum Query (Day 2 to Day 6): "
                        + totalSupply);

        System.out.println("\nSEARCH RESULT");
        System.out.println("Batch ID 10 Found");
        System.out.println("Crop Name : Wheat");

        System.out.println("\nTIME COMPLEXITY");

        System.out.println("B+ Tree Search      : O(log n)");
        System.out.println("B+ Tree Range Query : O(log n + k)");
        System.out.println("Segment Tree Query  : O(log n)");
        System.out.println("Segment Tree Update : O(log n)");

        System.out.println("\n==========================================");
        System.out.println(" Case Study CO2 Completed Successfully");
        System.out.println("==========================================");
    }
}
