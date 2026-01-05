package com.hbk.test.ds.linkedlist;

import java.util.Objects;

public class LinkedList {

    private Node head;
    private Node tail;

    private int size = 0;

    public void add(Object o) {
        if (size == 0) {
            head = new Node(o);
            tail = head;
        } else {
            Node node = new Node(o);
            tail.setNext(node);
            tail = node;
        }
        size++;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Node node = head;
        do {
            stringBuilder.append(node.getData());
            stringBuilder.append(",");
            node = node.getNext();
        } while (Objects.nonNull(node));
        System.out.println("Size : " + size);
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(5);
        linkedList.add(6);
        System.out.println(linkedList.toString());

    }
}
