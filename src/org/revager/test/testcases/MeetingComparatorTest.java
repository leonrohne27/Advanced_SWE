package org.revager.test.testcases;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Calendar;

import org.junit.Test;
import org.revager.app.comparators.MeetingComparator;
import org.revager.app.model.schema.Meeting;

public class MeetingComparatorTest {

    @Test
    public void compareEqualMeetings() {
        MeetingComparator comparator = new MeetingComparator();

        Calendar date = Calendar.getInstance();
        date.set(2026, Calendar.NOVEMBER, 17);

        Calendar start = Calendar.getInstance();
        start.set(2026, Calendar.NOVEMBER, 17, 9, 0);

        Meeting m1 = new Meeting();
        m1.setPlannedDate((Calendar) date.clone());
        m1.setPlannedStart((Calendar) start.clone());

        Meeting m2 = new Meeting();
        m2.setPlannedDate((Calendar) date.clone());
        m2.setPlannedStart((Calendar) start.clone());

        assertEquals(0, comparator.compare(m1, m2));
    }

    @Test
    public void compareSameDateDifferentStartTime() {
        MeetingComparator comparator = new MeetingComparator();

        Calendar date = Calendar.getInstance();
        date.set(2026, Calendar.NOVEMBER, 17);

        Calendar start1 = Calendar.getInstance();
        start1.set(2026, Calendar.NOVEMBER, 17, 9, 0);

        Calendar start2 = Calendar.getInstance();
        start2.set(2026, Calendar.NOVEMBER, 17, 13, 0);

        Meeting m1 = new Meeting();
        m1.setPlannedDate((Calendar) date.clone());
        m1.setPlannedStart((Calendar) start1.clone());

        Meeting m2 = new Meeting();
        m2.setPlannedDate((Calendar) date.clone());
        m2.setPlannedStart((Calendar) start2.clone());

        assertTrue(comparator.compare(m1, m2) < 0);
        assertTrue(comparator.compare(m2, m1) > 0);
    }

    @Test
    public void compareDifferentDates() {
        MeetingComparator comparator = new MeetingComparator();

        Calendar date1 = Calendar.getInstance();
        date1.set(2026, Calendar.NOVEMBER, 17);

        Calendar date2 = Calendar.getInstance();
        date2.set(2026, Calendar.NOVEMBER, 18);

        Calendar start = Calendar.getInstance();
        start.set(2026, Calendar.NOVEMBER, 17, 9, 0);

        Meeting m1 = new Meeting();
        m1.setPlannedDate((Calendar) date1.clone());
        m1.setPlannedStart((Calendar) start.clone());

        Meeting m2 = new Meeting();
        m2.setPlannedDate((Calendar) date2.clone());
        m2.setPlannedStart((Calendar) start.clone());

        assertTrue(comparator.compare(m1, m2) < 0);
        assertTrue(comparator.compare(m2, m1) > 0);
    }
}