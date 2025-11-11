package collection.iterable;

import java.util.Iterator;

public class MyArrMain {
    public static void main(String[] args) {
        MyArr arr = new MyArr(new int[]{1, 2, 3, 4});
        Iterator<Integer> iter = arr.iterator();
        System.out.println(" iter 사용 ");

        while (iter.hasNext()){
            Integer val = iter.next();
            System.out.println("val = " + val);
        }

        //추가 - 배열이거나 Iterable을 구현해야한다.
        System.out.println("for each 사용");
        for (int val : arr) {
            System.out.println("val = " + val);
        }
    }
}
