package com.jsp;

import java.util.List;

public class LibraryFine {

    public static long totalFineCents(
            List<Integer> daysLate) {

        long total = 0;

        for (Integer days : daysLate) {

            if (days == null || days <= 2) {
                continue;
            }

            if (days <= 7) {
                total += (days - 2) * 50L;
            } else {
                total += (5 * 50L)
                       + (days - 7) * 100L;
            }
        }

        return total;
    }

    public static void main(String[] args) {

        assert totalFineCents(List.of(0, 2, 3, 7, 9)) == 750;

        assert totalFineCents(List.of()) == 0;

        assert totalFineCents(List.of(2)) == 0;

        
        assert totalFineCents(List.of(7)) == 250;

  
        assert totalFineCents(List.of(9)) == 450;

        System.out.println(
            totalFineCents(
                List.of(0, 2, 3, 7, 9))
        );
    }
}
