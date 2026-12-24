//https://www.fastprep.io/problems/amazon-maximize-shipment-order-one-window

class Solution {
    public int[] maximizeShipmentOrder(int[] shipmentOrder, int windowSize) {
        // Write your code here.
        int windowStart = -1, windowEnd = 0, si = 0, n = shipmentOrder.length;
        int[] stk = new int[n];
        BitSet bs = new BitSet(n);

        for (int i = 0; i < n; i++){

            while (si > 0 && shipmentOrder[stk[si-1]] > shipmentOrder[i]){

                int head = stk[--si];
                
                if (i - head < windowSize) bs.set(head); 
            }

            stk[si++] = i;

            if (i >= windowSize - 1){

                int cur = bs.nextSetBit(i - windowSize + 1);

                if (cur > windowStart){
                    windowStart = cur;
                    windowEnd = i;
                }
            }
        }

        Arrays.sort(shipmentOrder, windowStart, windowEnd + 1);

        return shipmentOrder;
    }
}
