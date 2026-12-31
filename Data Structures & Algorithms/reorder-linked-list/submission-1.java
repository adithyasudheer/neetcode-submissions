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
    ListNode findMid(ListNode head)
    {
        ListNode dummy=new ListNode();
        dummy.next=head;
        ListNode slow=dummy, fast=dummy;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    ListNode rev(ListNode head)
    {
        if(head==null || head.next==null)
            return head;
        ListNode prev=null,ptr1=head,ptr2=head.next;
        while(ptr1!=null)
        {
            ptr1.next=prev;
            prev=ptr1;
            ptr1=ptr2;
            if(ptr2!=null)
                ptr2=ptr2.next;
        }
        return prev;
    }
    public void reorderList(ListNode head) 
    {
        ListNode mid=findMid(head);
        ListNode newHead=mid.next;
        mid.next=null;
        newHead=rev(newHead);
        ListNode t1;
        for(t1=head;t1!=null && newHead!=null;)
        {
            ListNode dummy=t1.next;
            t1.next=newHead;
            t1=dummy;
            dummy=newHead.next;
            newHead.next=t1;
            newHead=dummy;
        }
        if(t1!=null)
            t1.next=null;
        if(newHead!=null)
            newHead.next=null;
    }
}
