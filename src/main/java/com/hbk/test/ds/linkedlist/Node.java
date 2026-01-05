package com.hbk.test.ds.linkedlist;

public class Node {
//    private Node prev;
    private Object data;
    private Node next;

    public Node(Object data) {
        this.data = data;
    }

//    public Node getPrev() {
//        return prev;
//    }
//
//    public void setPrev(Node prev) {
//        this.prev = prev;
//    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
