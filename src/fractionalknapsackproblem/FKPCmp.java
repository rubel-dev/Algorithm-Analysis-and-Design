package fractionalknapsackproblem;

import java.util.Comparator;
import java.util.*;
public class FKPCmp implements Comparator<ItemData> {
    public int compare(ItemData i1, ItemData i2) {
        double d1, d2;
        d1 = new Double (i1.getProfit()/i1.getWeight());
        d2 = new Double(i2.getProfit() / i2.getWeight());
        if(d1 < d2) return 1;
        else return -1;

    }
}
