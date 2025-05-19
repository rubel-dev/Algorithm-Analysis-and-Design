package activitySelectionProblem;

import java.util.ArrayList;
import java.util.Collections;

public class ASPMain {
    public static void main(String[] args) {
        ArrayList<ASP> list = new ArrayList<>();
		ASP activity1 = new ASP();
		activity1.setActivity("A1");
		activity1.setStart(0);
		activity1.setFinish(6);
		
		ASP activity2 = new ASP();
		activity2.setActivity("A2");
		activity2.setStart(3);
		activity2.setFinish(4);
		
		ASP activity3 = new ASP();
		activity3.setActivity("A3");
		activity3.setStart(1);
		activity3.setFinish(2);
		
		list.add(activity1);
		list.add(activity2);
		list.add(activity3);
		
		Collections.sort(list, new ASPCMP());
		
		for(ASP problem: list) {
			System.out.println(problem.getActivity());
		}


    }
}
