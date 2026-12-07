package org.revager.test.testcases;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;
import org.revager.app.Application;
import org.revager.app.AspectManagement;
import org.revager.app.model.Data;
import org.revager.app.model.schema.Aspect;
import org.revager.app.model.schema.Review;

public class AspectManagementTest {

    @Test
    public void getAspectByCorrectId() {
        AspectManagement aspectManagement = Application.getInstance().getAspectMgmt();

        Aspect aspect = new Aspect();
        aspect.setId("1");
        aspect.setCategory("DummyCategory");
        aspect.setDescription("DummyDescription");
        aspect.setDirective("DummyDirective");

        Review review = new Review();
        review.getAspects().add(aspect);

        Data.getInstance().getResiData().setReview(review);

        Aspect result = aspectManagement.getAspect("1");

        assertEquals(aspect, result);

    }

    @Test
    public void getAspectByWrongId() {
        AspectManagement aspectManagement = Application.getInstance().getAspectMgmt();

        Aspect aspect = new Aspect();
        aspect.setId("1");
        aspect.setCategory("DummyCategory");
        aspect.setDescription("DummyDescription");
        aspect.setDirective("DummyDirective");

        Review review = new Review();
        review.getAspects().add(aspect);

        Data.getInstance().getResiData().setReview(review);

        Aspect result = aspectManagement.getAspect("2");

        assertNull(result);

    }

    @Test
    public void returnsCategoriesProperly() {
        Aspect asp1 = new Aspect();
        asp1.setId("1");
        asp1.setCategory("Category1");

        Aspect asp2 = new Aspect();
        asp2.setId("2");
        asp2.setCategory("Category2");

        Aspect asp3 = new Aspect();
        asp3.setId("3");
        asp3.setCategory("Category1");

        Review review = new Review();
        review.getAspects().add(asp1);
        review.getAspects().add(asp2);
        review.getAspects().add(asp3);

        Data.getInstance().getResiData().setReview(review);

        List<String> categories = Application.getInstance()
                .getAspectMgmt()
                .getCategories();

        assertEquals(2, categories.size());
        assertTrue(categories.contains("Category1"));
        assertTrue(categories.contains("Category2"));
    }

}
