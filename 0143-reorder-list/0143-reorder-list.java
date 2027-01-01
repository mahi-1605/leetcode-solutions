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
    public void reorderList(ListNode head) {
        if(head==null || head.next==null){
            return;
        }
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode t1=head;
        ListNode t2=slow.next;
        slow.next=null;
        t2=reverse(t2);
        while(t1!=null && t2!=null){
            ListNode temp1=t1.next;
            t1.next=t2;
            ListNode temp2=t2.next;
            t2.next=temp1;
            t1=temp1;
            t2=temp2;
        }
    }
    public ListNode reverse(ListNode head){
        if(head==null || head.next==null)return head;
        ListNode prev=null;
        ListNode curr=head;
        ListNode temp=null;
        while(curr!=null){
            temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;
    }
}