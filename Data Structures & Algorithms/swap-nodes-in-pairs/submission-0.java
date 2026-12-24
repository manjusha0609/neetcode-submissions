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
    public ListNode swapPairs(ListNode head) {
        //A->B->C->D
        if (head == null || head.next == null) {
            return head; //empty list or only 1 element => no swap
        }
        ListNode dummy=head.next; //B we need to return at the end
        ListNode prev=null; //to store ref to A once we switch the arrow to B->A
        while(head!=null && head.next !=null){
            if (prev != null) {
                prev.next = head.next;  // for second iteration Prev= A !=null so A.next = C.next = D here A->D
            }
            prev = head;  // first iteration prev = A, second iteration prev = C

            ListNode nextNode = head.next.next; //store nextNode which is C= head.next(B).next, second iter: nextNode = E
            head.next.next = head;      // B.next=A (head) B->A, second iter : C.next(D).next = C  so D->A
            
            head.next = nextNode;       // A.next = C so A->C, c.next = E C->E
            head = nextNode;            // Move to next pair , so head = C


        }
        return dummy; //return B
    }
}
