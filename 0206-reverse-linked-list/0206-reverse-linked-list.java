/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        Stack<Integer> arr = new Stack<>();
        while(head != null){
            arr.push(head.val);
            head = head.next;
        }
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while(!arr.isEmpty()) {
            temp.next = new ListNode(arr.pop());
            temp = temp.next;
        }

        return dummy.next;
    }
}