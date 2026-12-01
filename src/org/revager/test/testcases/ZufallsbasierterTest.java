package org.revager.test.testcases;

import org.junit.Before;
import org.junit.Test;
import org.revager.app.Application;
import org.revager.app.ApplicationControl;
import org.revager.app.FindingManagement;
import org.revager.app.ReviewManagement;
import org.revager.app.model.schema.Finding;
import org.revager.app.model.Data;
import org.revager.app.model.schema.Protocol;

import static org.junit.Assert.*;

import java.util.Calendar;
import java.util.List;
import java.util.Random;

public class ZufallsbasierterTest {

    private ReviewManagement reviewManagement;
    private FindingManagement findingManagement;
    private ApplicationControl applicationControl;
    private final Random random = new Random();

    @Before
    public void setUp() {
        reviewManagement = Application.getInstance().getReviewMgmt();
        findingManagement = Application.getInstance().getFindingMgmt();
        applicationControl = Application.getInstance().getApplicationCtl();
    }

    @Test(timeout = 10000)
    public void RandomReviewsHavePlausibleSizeAndValues() {

        List<String> severities = Data.getDefLangSeverities();
        int severitiesSize = severities.size();
        for (int i = 0; i < 1000; i++) {
            applicationControl.newReview();
            String reviewName = generateRandomString(5, 95);
            reviewManagement.setReviewName(reviewName);
            String productName = generateRandomString(5, 35);
            reviewManagement.setProductName(productName);
            String reviewDescription = generateRandomString(10, 100);
            reviewManagement.setReviewDescription(reviewDescription);
            String productVersion = "v" + String.valueOf(random.nextInt(9));
            reviewManagement.setProductVersion(productVersion);

            int numberOfFindings = random.nextInt(195) + 5;
            for (int j = 0; j < numberOfFindings; j++) {
                Finding finding = new Finding();
                String description = generateRandomString(10, 100);
                finding.setDescription(description);
                String severity = severities.get(random.nextInt(severitiesSize));
                findingManagement.setLocalizedSeverity(finding, severity);

                Calendar protocolDate = generateRandomCalendarDate();
                Protocol protocol = generateRandomProtocol(protocolDate);
                findingManagement.addFinding(finding, protocol);

                assertTrue(severities.contains(finding.getSeverity()));
                assertEquals(severity, finding.getSeverity());
                assertEquals(description, finding.getDescription());

                assertEquals(protocolDate, protocol.getDate());
                int protocolYear = protocol.getDate().get(Calendar.YEAR);
                assertTrue(protocolYear >= 2020 && protocolYear <= 2030);

            }

            assertEquals(productVersion, reviewManagement.getProductVersion());
            assertTrue(reviewName.length() >= 5 && reviewName.length() <= 100);

        }

    }

    private String generateRandomString(int min, int max) {
        return random.ints(97, 123)
                .limit((random.nextInt((max - min)) + min))
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();

    }

    private Protocol generateRandomProtocol(Calendar protocolDate) {
        Protocol protocol = new Protocol();
        protocol.setDate(protocolDate);
        protocol.setStart(generateRandomCalendarDate());
        protocol.setEnd(generateRandomCalendarDate());
        protocol.setLocation(generateRandomString(5, 35));
        protocol.setComments(generateRandomString(0, 100));

        return protocol;
    }

    private Calendar generateRandomCalendarDate() {
        int year = 2020 + random.nextInt(11);
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.DAY_OF_YEAR, 1 + random.nextInt(calendar.getActualMaximum(Calendar.DAY_OF_YEAR)));

        return calendar;
    }

}