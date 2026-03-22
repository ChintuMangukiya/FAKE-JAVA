public class LeetCode_24 {
    public static void main(String[] args) {
        ListNode listNode = new ListNode(1);

        listNode.next = new ListNode(2);
        listNode.next.next = new ListNode(3);
        listNode.next.next.next = new ListNode(4);

        ListNode nwe = swapPairs(listNode);
        System.out.println(nwe.val);
        System.out.println(nwe.next.val);
        System.out.println(nwe.next.next.val);
        System.out.println(nwe.next.next.next.val);
        System.out.println(nwe.next.next.next.next.val);
    }

    static ListNode swapPairs(ListNode head) {
        ListNode temp = head;
        ListNode everyTemp = null;
        ListNode manner = everyTemp;
        while(temp != null) {
            everyTemp = temp.next;
            everyTemp.next = temp;
            everyTemp.next.next = everyTemp.next.next.next;
            everyTemp = everyTemp.next;
            temp = temp.next;
        }
        return manner;
    }
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
}
