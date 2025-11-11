package collection.iterable;

import java.util.Iterator;

public class MyArr implements Iterable<Integer> {
    private int[] num;

    public MyArr(int[] num) {
        this.num = num;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new MyArrayIterator(num);
    }
}
