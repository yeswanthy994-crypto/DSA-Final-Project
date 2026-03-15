package learnpath;

import java.util.Scanner;

class ActivityNode {

    String activity;
    ActivityNode next;
}

public class ActivityLinkedList {

    ActivityNode head = null;

    public void addActivity(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Activity -> ");
        String act = sc.nextLine();

        ActivityNode newNode = new ActivityNode();

        newNode.activity = act;
        newNode.next = null;

        if (head == null)
            head = newNode;
        else {

            ActivityNode temp = head;

            while (temp.next != null)
                temp = temp.next;

            temp.next = newNode;
        }

        System.out.println("Activity Stored");
    }

    public void showActivities() {

        ActivityNode temp = head;

        while (temp != null) {

            System.out.println(temp.activity);

            temp = temp.next;
        }
    }
}