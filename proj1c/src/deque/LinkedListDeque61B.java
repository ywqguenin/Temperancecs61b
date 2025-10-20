package deque;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ArrayList; // import the ArrayList class
import java.util.List;

public class LinkedListDeque61B<T> implements Deque61B<T> {

    @Override
    public Iterator iterator() {
        return null;
    }

    private class Node {
        T item;
        Node next;
        Node prev;
        Node(T item, Node next,  Node prev) {
            this.next = next;
            this.prev = prev;
            this.item = item;
        }
    }

    private Node sentinel;
    private int size;

    public LinkedListDeque61B(){
        sentinel = new Node(null, null, null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;


    }


    @Override
    public void addFirst(T x) {
        Node first = new Node(x, sentinel.next, sentinel);
        sentinel.next.prev = first;
        sentinel.next = first;
        size += 1;

    }

    @Override
    public void addLast(T x) {
        Node last = new Node(x, sentinel, sentinel.prev);
        sentinel.prev.next = last;
        sentinel.prev = last;
        size += 1;

    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        Node p = sentinel.next;
        while (p != sentinel){
            returnList.add(p.item);
            p = p.next;
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()){
            return null;
        }
        T returnItem = sentinel.next.item;
        sentinel.next.next.prev = sentinel;
        sentinel.next = sentinel.next.next;
        size -= 1;
        return returnItem;
    }

    @Override
    public T removeLast() {
        if (isEmpty()){
            return null;
        }
        T returnItem = sentinel.prev.item;
        sentinel.prev.prev.next = sentinel;
        sentinel.prev = sentinel.prev.prev;
        size -= 1;
        return returnItem;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= this.size){
            return null;
        }
        T returnItem = null;
        int count = 0;
        Node p = sentinel.next;
        while (p != sentinel){
            if (count == index){
                returnItem = p.item;
            }
            p = p.next;
            count += 1;
        }
        return returnItem;

    }

    // LinkedListDeque is not recursive, so we need a helper method
    @Override
    public T getRecursive(int index) {
        return getRecursiveHelper(sentinel.next, index);
    }

    private T getRecursiveHelper(Node p, int index) {
        if (index < 0 || index >= this.size){
            return null;
        }
        if (index == 0){
            return p.item;
        }
        return getRecursiveHelper(p.next, index - 1);
    }


}

