package com.mycompany.registrationlogin;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Oratile
 */
public class MessageTest {

    @Test
    public void testMessageLengthSuccess() {
        Message tester = new Message();
        String result = tester.checkMessageLength("Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testRecipientCellSuccess() {
        Message tester = new Message();
        String result = tester.checkRecipientCell("+27718693002");
        assertEquals("Cell phone number successfully captured.", result);
    }

    @Test
    public void testArrayDataOperationsIntegration() {
        Message.mockResetArrays();
        
        Message msg1 = new Message();
        msg1.setMessageID("1111111111");
        msg1.setRecipientCell("+27711111111");
        msg1.setMessageContent("Short item entry statement.");
        msg1.createMessageHash("1111111111", "Short item entry statement.");
        msg1.SentMessage(3); // Ingest as Stored

        Message msg2 = new Message();
        msg2.setMessageID("2222222222");
        msg2.setRecipientCell("+27722222222");
        msg2.setMessageContent("This is explicitly designed to act as the longest message logged inside the database array.");
        msg2.createMessageHash("2222222222", "This is explicitly designed to act as the longest message logged inside the database array.");
        msg2.SentMessage(3); // Ingest as Stored

        // 1. Assert Longest Stored Message extraction rules function correctly
        String longestReport = msg1.displayLongestStoredMessage();
        assertTrue(longestReport.contains("longest message logged"), "Should locate the longest message correctly");

        // 2. Assert ID Database Querying Functionality works
        String searchQueryResult = msg1.searchByMessageID("1111111111");
        assertTrue(searchQueryResult.contains("+27711111111"), "Should locate the accurate cell number");

        // 3. Assert Drop Deletion processing logic rules behave perfectly
        boolean removeStatus = msg1.deleteMessageByID("1111111111");
        assertTrue(removeStatus, "Deletion mapping flag status must declare true execution updates");

        // 4. Assert re-query confirms that the record has been wiped
        String followUpSearch = msg1.searchByMessageID("1111111111");
        assertTrue(followUpSearch.contains("could not be found"), "The dropped index should no longer exist");
    }
}