package org.revager.test.testcases;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Calendar;

import org.junit.Test;
import org.revager.app.comparators.ProtocolComparator;
import org.revager.app.model.schema.Protocol;

public class ProtocolComparatorTest {

    @Test
    public void compareEqualProtocols() {
        ProtocolComparator comparator = new ProtocolComparator();

        Calendar date = Calendar.getInstance();
        Calendar start = Calendar.getInstance();

        Protocol p1 = new Protocol();
        p1.setDate((Calendar) date.clone());
        p1.setStart((Calendar) start.clone());

        Protocol p2 = new Protocol();
        p2.setDate((Calendar) date.clone());
        p2.setStart((Calendar) start.clone());

        assertEquals(0, comparator.compare(p1, p2));
    }

    @Test
    public void compareSameDateDifferentStartTime() {
        ProtocolComparator comparator = new ProtocolComparator();

        Calendar date = Calendar.getInstance();

        Calendar start1 = Calendar.getInstance();
        start1.set(Calendar.HOUR_OF_DAY, 9);

        Calendar start2 = Calendar.getInstance();
        start2.set(Calendar.HOUR_OF_DAY, 13);

        Protocol p1 = new Protocol();
        p1.setDate((Calendar) date.clone());
        p1.setStart((Calendar) start1.clone());

        Protocol p2 = new Protocol();
        p2.setDate((Calendar) date.clone());
        p2.setStart((Calendar) start2.clone());

        assertTrue(comparator.compare(p1, p2) < 0);
        assertTrue(comparator.compare(p2, p1) > 0);
    }

    @Test
    public void compareDifferentDates() {
        ProtocolComparator comparator = new ProtocolComparator();

        Calendar date1 = Calendar.getInstance();
        date1.set(2026, Calendar.NOVEMBER, 17);

        Calendar date2 = Calendar.getInstance();
        date2.set(2026, Calendar.NOVEMBER, 18);

        Calendar start = Calendar.getInstance();

        Protocol p1 = new Protocol();
        p1.setDate((Calendar) date1.clone());
        p1.setStart((Calendar) start.clone());

        Protocol p2 = new Protocol();
        p2.setDate((Calendar) date2.clone());
        p2.setStart((Calendar) start.clone());

        assertTrue(comparator.compare(p1, p2) < 0);
        assertTrue(comparator.compare(p2, p1) > 0);
    }
}