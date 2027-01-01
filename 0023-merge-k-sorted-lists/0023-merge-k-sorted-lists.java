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
    public ListNode mergeKLists(ListNode[] lists) {
        //////comparitor or lambda function present here in far important
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);///min heap for storing first node of each linkedlist
        //as first returned node is stored in sorted so we wil do work accorsingly
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        for(int i=0; i<lists.length;i++){
            if(lists[i] != null){
                pq.add(lists[i]);///puri list nahin add ho rahi bas ek element of single list add ho raha starting wala
            }

        }
        while(!pq.isEmpty()){
            ListNode node = pq.poll();/// as min heap hai so ye part sorted hoga
            temp.next = node;
            temp = node;
            //ab isko linkedlist puri ke all elements daal do in PQ
            if(node.next != null){//agli node hi add karo, na ki currrent node
                pq.add(node.next);///as agli node hi dalni as khud toh is node ko abhi pq se nikala hai ji
                node = node.next;
            }
        }
        return dummy.next;
    }
}