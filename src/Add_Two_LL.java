public class Add_Two_LL {
    public ListNode add(ListNode l1, ListNode l2){
        ListNode dummy=new ListNode(0);
        ListNode newList=dummy;
        int carry=0;

        while(l1!=null || l2!=null || carry!=0){
            int num1 = (l1 != null) ? l1.val : 0;
            int num2 = (l2 != null) ? l2.val : 0;

            int sum=num1+num2+carry;
            carry=sum/10;

            newList.next=new ListNode(sum%10);
            newList=newList.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;

        }
        return dummy.next;

    }
}
