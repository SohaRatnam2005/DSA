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
    public int pairSum(ListNode head) {
        
        ArrayList<Integer> arr = new ArrayList<>();

        ListNode temp = head;

        // Convert linked list into ArrayList
        while (temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }

        int left = 0;
        int right = arr.size() - 1;

        int maxSum = 0;

        while (left < right) {
            int sum = arr.get(left) + arr.get(right);

            maxSum = Math.max(maxSum, sum);

            left++;
            right--;
        }

        return maxSum;
    }
}