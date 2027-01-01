/*
Question: Given the head of a singly linked list, reverse the list
and return the new head. Print the reversed list.

Sample Input:
5
1 2 3 4 5

Sample Output:
5 4 3 2 1
*/

import java.util.Scanner;

public class ReverseLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node reverse(Node head) {
        Node prev = null;
        Node current = head;

        while (current != null) {
            Node next = current.next; // save the rest of the list
            current.next = prev;      // reverse the link
            prev = current;
            current = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;
        for (int i = 0; i < n; i++) {
            Node node = new Node(sc.nextInt());
            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }

        Node reversed = reverse(head);
        StringBuilder out = new StringBuilder();
        for (Node cur = reversed; cur != null; cur = cur.next) {
            if (out.length() > 0) out.append(' ');
            out.append(cur.data);
        }
        System.out.println(out);
        sc.close();
    }
}
