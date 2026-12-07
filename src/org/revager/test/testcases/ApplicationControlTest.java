package org.revager.test.testcases;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.revager.app.Application;
import org.revager.app.ApplicationControl;
import org.revager.app.ReviewManagement;
import org.revager.app.model.Data;

public class ApplicationControlTest {
    @Test
    public void testReviewNameSuggestionWithReviewName() {

        ApplicationControl control = new ApplicationControl();

        ReviewManagement reviewMgmt = Application.getInstance().getReviewMgmt();

        reviewMgmt.setReviewName("New Review");
        reviewMgmt.setProductName("Product");
        reviewMgmt.setProductVersion("1.0");

        String result = control.getReviewNameSuggestion();

        assertTrue(result.endsWith("New_Review"));
    }

    @Test
    public void testReviewNameSuggestionWithoutProductName() {

        ApplicationControl control = new ApplicationControl();

        ReviewManagement reviewMgmt = Application.getInstance().getReviewMgmt();

        reviewMgmt.setReviewName("");
        reviewMgmt.setProductName("ProcuctXY");
        reviewMgmt.setProductVersion("2.0");

        String result = control.getReviewNameSuggestion();

        assertTrue(result.endsWith("Review_ProductXY_2.0"));
    }

    @Test
    public void testClearReviewResetsReviewData() {

        ApplicationControl control = new ApplicationControl();
        Data.getInstance().getResiData().getReview().setName("Test Review");
        Data.getInstance().getResiData().getReview().setDescription("Description");
        control.clearReview();
        assertEquals("", Data.getInstance().getResiData().getReview().getName());
        assertEquals("", Data.getInstance().getResiData().getReview().getDescription());
        assertEquals("", Data.getInstance().getResiData().getReview().getComments());
    }
}
