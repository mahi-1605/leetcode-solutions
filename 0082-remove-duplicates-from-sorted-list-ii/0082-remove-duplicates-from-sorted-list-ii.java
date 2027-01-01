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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null || head.next==null)return head;
        ListNode dummy=new ListNode(0);
        ListNode prev=dummy;
        ListNode curr=head;
        ListNode nxt=head.next;
        while(curr!=null ){
            boolean repeat=false;
            while(nxt!=null && curr.val==nxt.val ){
                curr=nxt;
                nxt=nxt.next;
                repeat=true;
            }
            if(repeat){
                prev.next=nxt;
                curr=nxt;
                nxt=(nxt!=null)?nxt.next:null;
                continue;
            }
            prev.next=curr;
            prev=curr;
            curr=curr.next;
            nxt=(nxt!=null) ? nxt.next : null;
        }
        return dummy.next;
    }
}