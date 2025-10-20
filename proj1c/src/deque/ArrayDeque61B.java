package deque;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.lang.Math;

//T[] items = (T[]) new Object[8];  // ✅ 正确

public class ArrayDeque61B<T> implements Deque61B<T> {

    private T[] items;
    private int size;
    private int First;
    private int Last;
    private int nextFirst; //指向下一个“addFirst”要插入的位置
    private int nextLast;

    public ArrayDeque61B() {
        items = (T[]) new Object[8]; //初始容量为2
        size = 0;
        First = 0;
        Last = 0;
        nextFirst = 0;
        nextLast = 1;
    }

//    private int adjustIndex(int index) {
//        if (index == items.length) {
//            index = 0;
//        }
//        return index;
//    }

    private void resize(int capacity) {
        T[] a = (T[]) new Object[capacity];
        int currentOldIndex = getNextIndex(nextFirst);
        for (int i = 0; i < size; i++) {
            a[i] = items[currentOldIndex];
            currentOldIndex = getNextIndex(currentOldIndex);

        }
        items = a;

        nextFirst = capacity - 1;
        nextLast = size;

//        First = 0;
//        Last = size -1;
    }

    private int getPreviousIndex(int index){
        return (index - 1 + items.length) % items.length;
    }

    private int getNextIndex(int index){
        return (index + 1) % items.length;
    }

    @Override
    public void addFirst(T x) {
        if (size == items.length) {
            resize(size * 2);
        }
        items[nextFirst] = x;
        nextFirst = getPreviousIndex(nextFirst); //先插入再移动

        size += 1;


    }

    @Override
    public void addLast(T x) {
        if (size == items.length){
            resize(size * 2);
        }

        items[nextLast] = x;

        nextLast = getNextIndex(nextLast);

        size += 1;

    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        int index = getNextIndex(nextFirst);
        for (int i = 0; i < size; i++) {
            returnList.add(items[index]);

            index = getNextIndex(index);
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (size == 0) {
            return null;
        }
        int firstIndex = getNextIndex(nextFirst);
        T itemToReturn = items[firstIndex];
        items[firstIndex] = null;
        nextFirst = firstIndex;
        size--;

        return itemToReturn;
    }

    @Override
    public T removeLast() {
        if (size == 0) {
            return null;
        }
        int lastIndex = getPreviousIndex(nextLast);
        T itemToReturn = items[lastIndex];
        items[lastIndex] = null;
        nextLast = lastIndex;
        size--;

        return itemToReturn;
    }



    @Override
    public T get(int index) {
        if (index < 0 || index >= size){
            return null;
        }
        int actualIndex = (nextFirst + 1 + index) % items.length;

        return items[actualIndex];
    }

    @Override
    public T getRecursive(int index) {
        throw new UnsupportedOperationException("No need to implement getRecursive for proj 1b");
    }

    @Override
    public Iterator iterator() {
        return null;
    }
}


