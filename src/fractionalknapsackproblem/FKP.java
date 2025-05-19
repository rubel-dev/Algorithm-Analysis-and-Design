package fractionalknapsackproblem;

import java.util.ArrayList;
import java.util.Collections;

public class FKP {
    public static void main(String[] args) {
        ArrayList<ItemData> list = new ArrayList<>();

     
        ItemData i1 = new ItemData();
        i1.setObject(1);
        i1.setProfit(60);
        i1.setWeight(10);

        ItemData i2 = new ItemData();
        i2.setObject(2);
        i2.setProfit(100);
        i2.setWeight(20);

        ItemData i3 = new ItemData();
        i3.setObject(3);
        i3.setProfit(120);
        i3.setWeight(30);

        list.add(i1);
        list.add(i2);
        list.add(i3);

        int capacity = 50;
        double totalProfit = 0;

        
        Collections.sort(list, new FKPCmp());

       
        System.out.println("\nSelecting items for knapsack:");
        for (ItemData item : list) {
            if (capacity == 0)
                break;

            if (capacity >= item.getWeight()) {
                
                capacity -= item.getWeight();
                totalProfit += item.getProfit();
                 
            } else {
                
                double fraction = (double) capacity / item.getWeight();
                totalProfit += item.getProfit() * fraction;
                
                capacity = 0;
            }
        }

        System.out.println("\nMaximum Profit = " + totalProfit);
    }
}
