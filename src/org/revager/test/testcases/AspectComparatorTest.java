package org.revager.test.testcases;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Locale.Category;

import org.junit.Test;
import org.revager.app.comparators.AspectComparator;
import org.revager.app.model.schema.Aspect;

public class AspectComparatorTest {

    @Test
    public void compareEqualAspects() {
        AspectComparator comparator = new AspectComparator();

        Aspect asp1 = new Aspect();
        asp1.setDirective("Dir");
        asp1.setDescription("Desc");
        asp1.setCategory("Cat");

        Aspect asp2 = new Aspect();
        asp2.setDirective("Dir");
        asp2.setDescription("Desc");
        asp2.setCategory("Cat");

        assertEquals(0, comparator.compare(asp1, asp2));
    }

    @Test
    public void compareDifferentDirective() {
        AspectComparator comparator = new AspectComparator();

        Aspect asp1 = new Aspect();
        asp1.setDirective("A");
        asp1.setDescription("Same");
        asp1.setCategory("Same");

        Aspect asp2 = new Aspect();
        asp2.setDirective("B");
        asp2.setDescription("Same");
        asp2.setCategory("Same");

        assertTrue(comparator.compare(asp1, asp2) < 0);
        assertTrue(comparator.compare(asp2, asp1) > 0);
    }

    @Test
    public void compareDifferentDescription() {
        AspectComparator comparator = new AspectComparator();

        Aspect asp1 = new Aspect();
        asp1.setDirective("Same");
        asp1.setDescription("A");
        asp1.setCategory("Same");

        Aspect asp2 = new Aspect();
        asp2.setDirective("Same");
        asp2.setDescription("B");
        asp2.setCategory("Same");

        assertTrue(comparator.compare(asp1, asp2) < 0);
        assertTrue(comparator.compare(asp2, asp1) > 0);
    }

    @Test
    public void compareDifferentCategory() {
        AspectComparator comparator = new AspectComparator();

        Aspect asp1 = new Aspect();
        asp1.setDirective("Same");
        asp1.setDescription("Same");
        asp1.setCategory("A");

        Aspect asp2 = new Aspect();
        asp2.setDirective("Same");
        asp2.setDescription("Same");
        asp2.setCategory("B");

        assertTrue(comparator.compare(asp1, asp2) < 0);
        assertTrue(comparator.compare(asp2, asp1) > 0);
    }

}
