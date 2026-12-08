// 92. Reverse Linked List II

// My solution takes O(k) time complexity, can solve it in O(1) space complexity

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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left==right){
            return head;
        }

        Stack<Integer> s = new Stack<>();
        ListNode i = new ListNode();
        i=head;

        ListNode l = new ListNode();

        for(int j=1;j<=right;j++){
            if(j==left){
                l=i;
            }
            if(j>=left){
                s.push(i.val);
            }
            i=i.next;
        }

        while(!s.isEmpty()){
            l.val=s.pop();
            l=l.next;
        }

        return head;

    }
}
