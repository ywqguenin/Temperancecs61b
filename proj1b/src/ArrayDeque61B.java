import java.util.List;
import java.lang.Math;

//T[] items = (T[]) new Object[8];  // ✅ 正确

public class ArrayDeque61B<T> implements Deque61B<T> {

    private T[] items;
    private int size;
    private int nextFirst; //指向下一个“addFirst”要插入的位置
    private int nextLast;

    public ArrayDeque61B() {
        T[] items = (T[]) new Object[8]; //初始容量为2
        size = 0;
        nextFirst = 0;
        nextLast = 0;
    }
    @Override
    public void addFirst(T x) {

    }

    @Override
    public void addLast(T x) {

    }

    @Override
    public List<T> toList() {
        return List.of();
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public T removeFirst() {
        return null;
    }

    @Override
    public T removeLast() {
        return null;
    }

    @Override
    public T get(int index) {
        return null;
    }

    @Override
    public T getRecursive(int index) {
        return null;
    }
}

