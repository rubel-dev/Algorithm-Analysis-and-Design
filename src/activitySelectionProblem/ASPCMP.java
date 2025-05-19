package activitySelectionProblem;
import java.util.*;

public class ASPCMP implements Comparator<ASP> {
    public int compare(ASP o1, ASP o2) {
        return o1.getFinish() - o2.getFinish();
    }
}
