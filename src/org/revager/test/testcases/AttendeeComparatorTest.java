package org.revager.test.testcases;

import static org.junit.Assert.*;

import org.junit.Test;
import org.revager.app.comparators.AttendeeComparator;
import org.revager.app.model.schema.Attendee;
import org.revager.app.model.schema.Role;

public class AttendeeComparatorTest {

    @Test
    public void isSameAttendee() {
        AttendeeComparator comparator = new AttendeeComparator();
        Attendee attendee1 = new Attendee();
        Attendee attendee2 = new Attendee();

        attendee1.setId("1");
        attendee2.setId("2");

        attendee1.setName("Luca");
        attendee2.setName("Luca");

        attendee1.setContact("dummyContact");
        attendee2.setContact("dummyContact");

        attendee1.setRole(Role.REVIEWER);
        attendee2.setRole(Role.REVIEWER);

        assertEquals(0, comparator.compare(attendee1, attendee2));

    }

    @Test
    public void isDifferentName() {
        AttendeeComparator comparator = new AttendeeComparator();
        Attendee attendee1 = new Attendee();
        Attendee attendee2 = new Attendee();

        attendee1.setId("1");
        attendee2.setId("2");

        attendee1.setName("Leon");
        attendee2.setName("Luca");

        attendee1.setContact("dummyContact");
        attendee2.setContact("dummyContact");

        attendee1.setRole(Role.REVIEWER);
        attendee2.setRole(Role.REVIEWER);

        assertTrue(comparator.compare(attendee1, attendee2) != 0);

    }

    @Test
    public void isDifferentContact() {
        AttendeeComparator comparator = new AttendeeComparator();
        Attendee attendee1 = new Attendee();
        Attendee attendee2 = new Attendee();

        attendee1.setId("1");
        attendee2.setId("2");

        attendee1.setName("Luca");
        attendee2.setName("Luca");

        attendee1.setContact("dummyContact");
        attendee2.setContact("dummyContactDifferent");

        attendee1.setRole(Role.REVIEWER);
        attendee2.setRole(Role.REVIEWER);

        assertTrue(comparator.compare(attendee1, attendee2) != 0);

    }

    @Test
    public void isDifferentRole() {
        AttendeeComparator comparator = new AttendeeComparator();
        Attendee attendee1 = new Attendee();
        Attendee attendee2 = new Attendee();

        attendee1.setId("1");
        attendee2.setId("2");

        attendee1.setName("Luca");
        attendee2.setName("Luca");

        attendee1.setContact("dummyContact");
        attendee2.setContact("dummyContact");

        attendee1.setRole(Role.MODERATOR);
        attendee2.setRole(Role.REVIEWER);

        assertTrue(comparator.compare(attendee1, attendee2) != 0);

    }

    @Test
    public void isNullPointerException() {
        AttendeeComparator comparator = new AttendeeComparator();
        Attendee attendee1 = new Attendee();
        Attendee attendee2 = new Attendee();

        attendee1.setId("1");

        attendee1.setName("Luca");

        attendee1.setContact("dummyContact");

        attendee1.setRole(Role.REVIEWER);

        try {
            assertTrue(comparator.compare(attendee1, attendee2) != 0);
        } catch (NullPointerException e) {
        }

    }
}
