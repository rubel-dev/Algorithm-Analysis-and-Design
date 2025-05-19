package huffmancoding;

import java.util.PriorityQueue;
import java.util.Scanner;

public class Huffmancoding {

    public static void printCode(HuffmanNode root, String s) {
        if(root.left == null && root.right == null && Character.isLetter((root.c))) {
            System.out.println(root.c + ":" + s);
            return;
        }
        printCode(root.left, s + "0");
        printCode(root.right, s + "1");
    }
    public static void main(String[] args) {
        int n = 6;
        char[] charArray = { 'a', 'b', 'c', 'd', 'e', 'f' };
        int[] charfreq = { 5, 9, 12, 13, 16, 45 };

        PriorityQueue<HuffmanNode> q = new PriorityQueue<HuffmanNode>(n, new MyComparator());

        for(int i = 0; i < n; i++) {
            HuffmanNode h = new HuffmanNode();
            h.c = charArray[i];
            h.data = charfreq[i];
            h.left = null;
            h.right = null;
            q.add(h);

        }

        HuffmanNode root = null;
        while(q.size() > 1) {
            HuffmanNode x = q.peek();
            q.poll();

            HuffmanNode y = q.peek();
            q.poll();

            HuffmanNode k = new HuffmanNode();
            k.data = x.data + y.data;
            k.c = '-';
            k.left = x;

            k.right = y;

            root = k;
            q.add(k);

        }
        printCode(root, "");

    }
}
