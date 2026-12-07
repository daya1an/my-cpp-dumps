/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {

        // Set<ListNode> set = new HashSet();
        // ListNode curr = head;
        // while(curr != null){
        //     if (set.contains(curr)){
        //         return true;
        //     }
        //     else{
        //         set.add(curr);
        //         curr = curr.next;
        //     }
        // }
        // return false;
        // runtime = 8ms

        
        ListNode fast = head, slow = head;

        while (fast != null && fast.next != null){
            
            slow = slow.next;

            fast = fast.next.next;

            if (slow == fast) return true;
        }

        return false;

        // runtime = 0ms
    }
}
