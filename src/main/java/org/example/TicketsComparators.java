package org.example;

import java.util.Comparator;

public class TicketsComparators {
    public static Comparator<Ticket> comparePriority = Comparator.comparingInt(Ticket::getPriority);
    public static Comparator<Ticket> compareCreation = Comparator.comparing(Ticket::getCreatedAt);
    public static Comparator<Ticket> combinedcomparator = compareCreation.thenComparing(comparePriority);
}
