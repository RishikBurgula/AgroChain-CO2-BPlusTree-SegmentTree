public class AgroChainSegmentTree {

    int[] tree;
    int n;

    AgroChainSegmentTree(int[] production) {
        n = production.length;
        tree = new int[4 * n];
        build(production, 0, n - 1, 1);
    }

    void build(int[] arr, int start, int end, int node) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, start, mid, 2 * node);
        build(arr, mid + 1, end, 2 * node + 1);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    int query(int start, int end, int node, int left, int right) {

        if (right < start || left > end)
            return 0;

        if (left <= start && end <= right)
            return tree[node];

        int mid = (start + end) / 2;

        return query(start, mid, 2 * node, left, right)
                + query(mid + 1, end, 2 * node + 1, left, right);
    }

    void update(int start, int end, int node,
                int index, int value) {

        if (start == end) {
            tree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (index <= mid)
            update(start, mid, 2 * node, index, value);
        else
            update(mid + 1, end, 2 * node + 1, index, value);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    public static void main(String[] args) {

        int[] production = {1200, 1450, 1100, 900, 1300};

        AgroChainSegmentTree st =
                new AgroChainSegmentTree(production);

        System.out.println("====================================");
        System.out.println(" AGROCHAIN PRODUCTION ANALYSIS");
        System.out.println("====================================");

        System.out.println("\nRegional Production Data:");

        for (int i = 0; i < production.length; i++) {
            System.out.println("Region " + (i + 1)
                    + " : " + production[i] + " Tons");
        }

        int total =
                st.query(0, production.length - 1,
                        1, 1, 3);

        System.out.println("\nProduction from Region 2 to Region 4");
        System.out.println("Total Production = "
                + total + " Tons");

        System.out.println("\nNew Harvest Data Received");
        System.out.println("Updating Region 3 Production");
        System.out.println("Old Value = 1100 Tons");
        System.out.println("New Value = 1600 Tons");

        st.update(0,
                production.length - 1,
                1,
                2,
                1600);

        int updatedTotal =
                st.query(0,
                        production.length - 1,
                        1,
                        1,
                        3);

        System.out.println("\nUpdated Production Analysis");
        System.out.println("Production from Region 2 to Region 4");

        System.out.println("Total Production = "
                + updatedTotal + " Tons");

        System.out.println("\nSegment Tree Analytics Completed");
    }
}
