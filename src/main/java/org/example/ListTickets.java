package org.example;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class ListTickets {
    private int priority;
    private String createdAt;
    private List<Ticket> list;
    public List<Ticket> sortAnonymous(List<Ticket> list){
        list.sort(new Comparator<Ticket>() {
            @Override
            public int compare(Ticket o1, Ticket o2) {
                return o1.getId() - o2.getId();
            }
        });
        return list;
    }
    public List<Ticket> sortLambda(List<Ticket> list){
        list.sort((t1, t2) -> t1.getId() - t2.getId());
        return list;
    }
}
