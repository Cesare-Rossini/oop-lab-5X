package it.unibo.collections.comparators;

import java.util.Comparator;

public class TreeSetComparator implements Comparator<String> {

    @Override
    public int compare(final String first, final String second) {
        final double o1 = Double.parseDouble(first);
        final double o2 = Double.parseDouble(second);
        
        if (o1 > o2) {
            return 1;
        } else if (o1 == o2){
            return 0;
        } else {
            return -1;
        }
    }
}
