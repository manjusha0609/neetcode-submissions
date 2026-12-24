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
        ListNode dummy = new ListNode(-1);
        dummy.next=head; //dummy->A->B->C->D->E , left = 2, right = 4 , we need A->D->C->B->E
        ListNode prev=dummy;//prev=dummy

        for(int i=0;i<left-1;i++){
            prev=prev.next; // i=0: prev=A, then stop iter
        }
        ListNode subListHead = prev.next; //sublisthead B
        ListNode subListTail = subListHead; //tail = B
        for (int i = 0; i < right - left; i++) { // 4-2 = 2 this iter goes for 0 to i<2  so 0,1 i.e 2 iterations
            subListTail = subListTail.next; //finding tail B>C>D
        }
        ListNode nextNode = subListTail.next; //E
        subListTail.next = null; // removing D->E
        prev.next = reverseList(subListHead); //A.next = revesal of subarray head that is D here so A->D
        subListHead.next= nextNode; //B in line 21 so B.next = E so B->E
        return dummy.next;
    }
    private ListNode reverseList(ListNode head) {
        ListNode prev = null; //B>C>D
        ListNode curr = head; //curr = B

        while (curr != null) {
            ListNode temp = curr.next; //temp=C , temp=D, temp= null
            curr.next = prev; // B.next = null, C.next = B, D.next=C
            prev = curr; //prev = B, prev = C, prev =D
            curr = temp; // curr = C, curr = D, curr = null  so loop breaks
        }
        return prev;// return D
    }

}