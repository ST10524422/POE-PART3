package com.mycompany.registrationlogin;

import java.util.Random;

/**
 * @author Oratile
 */
public class Message {

    private String messageID;
    private String recipientCell;
    private String messageContent;
    private String messageHash;
    private String deliveryStatus;
    
    // Global Static Tracking Counters
    private static int totalMessagesSent = 0;
    private static int arrayCounter = 0;

    // Part 3 Required Arrays for Data Operations
    private static String[] sentMessagesArray = new String[100];
    private static String[] disregardedMessagesArray = new String[100];
    private static String[] storedMessagesArray = new String[100];
    private static String[] messageHashArray = new String[100];
    private static String[] messageIdArray = new String[100];
    private static String[] recipientArray = new String[100];

    public boolean checkMessageID(String messageID) {
        if (messageID == null) return false;
        return messageID.length() <= 10;
    }

    public String checkRecipientCell(String cell) {
        if (cell == null) return "Cell phone number layout error.";
        if (cell.startsWith("+") || (cell.length() == 11 && cell.startsWith("27")) || cell.startsWith("085")) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String generateRandomID() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        this.messageID = sb.toString();
        return this.messageID;
    }

    public String checkMessageLength(String message) {
        if (message == null) return "Please enter a message of less than 250 characters.";
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int exceededBy = message.length() - 250;
            return "Message exceeds 250 characters by " + exceededBy + "; please reduce the size.";
        }
    }

    public String createMessageHash(String id, String msg) {
        if (id == null || id.length() < 2 || msg == null || msg.trim().isEmpty()) {
            return "00:0:EMPTY";
        }
        String firstTwoId = id.substring(0, 2);
        int messageLength = msg.length();
        
        String[] words = msg.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z]", "").toUpperCase();
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z]", "").toUpperCase();
        
        this.messageHash = firstTwoId + ":" + messageLength + ":" + firstWord + lastWord;
        return this.messageHash;
    }

    public String SentMessage(int choice) {
        // Capture into parallel tracking arrays
        messageIdArray[arrayCounter] = this.messageID;
        messageHashArray[arrayCounter] = this.messageHash;
        recipientArray[arrayCounter] = this.recipientCell;

        switch (choice) {
            case 1:
                this.deliveryStatus = "Message successfully sent";
                sentMessagesArray[arrayCounter] = this.messageContent;
                totalMessagesSent++;
                arrayCounter++;
                return "Message successfully sent.";
            case 2:
                this.deliveryStatus = "Disregarded";
                disregardedMessagesArray[arrayCounter] = this.messageContent;
                arrayCounter++;
                return "Press 0 to delete the message.";
            case 3:
                this.deliveryStatus = "Message successfully stored";
                storedMessagesArray[arrayCounter] = this.messageContent;
                arrayCounter++;
                return "Message successfully stored.";
            default:
                this.deliveryStatus = "Unknown";
                return "Invalid selection.";
        }
    }

    public String printMessages() {
        return "Message ID: " + this.messageID + "\n" +
               "Message Hash: " + this.messageHash + "\n" +
               "Recipient: " + this.recipientCell + "\n" +
               "Message: " + this.messageContent;
    }

    public int returnTotalMessagess() {
        return totalMessagesSent;
    }

    // ==========================================
    //          PART 3 ARRAY OPERATIONS          
    // ==========================================

    // Feature A: Display recipient details for all stored records
    public String displayStoredRecipients() {
        StringBuilder sb = new StringBuilder("--- Stored Messages Destinations ---\n");
        boolean found = false;
        for (int i = 0; i < arrayCounter; i++) {
            if (storedMessagesArray[i] != null) {
                sb.append("Recipient: ").append(recipientArray[i])
                  .append(" | Message Contents: ").append(storedMessagesArray[i]).append("\n");
                found = true;
            }
        }
        return found ? sb.toString() : "No messages are currently labeled under 'Stored' archive flags.";
    }

    // Feature B: Display the longest message found in stored status arrays
    public String displayLongestStoredMessage() {
        int longestIndex = -1;
        int maxLen = -1;
        
        for (int i = 0; i < arrayCounter; i++) {
            if (storedMessagesArray[i] != null && storedMessagesArray[i].length() > maxLen) {
                maxLen = storedMessagesArray[i].length();
                longestIndex = i;
            }
        }
        
        if (longestIndex != -1) {
            return "--- Longest Stored Message Profile ---\n" +
                   "Recipient: " + recipientArray[longestIndex] + "\n" +
                   "Length: " + maxLen + " characters\n" +
                   "Message Body: " + storedMessagesArray[longestIndex];
        }
        return "No stored messages available to evaluate character lengths.";
    }

    // Feature C: Search for a message by its tracking ID
    public String searchByMessageID(String searchId) {
        if (searchId == null || searchId.trim().isEmpty()) return "Invalid tracking code criteria.";
        
        for (int i = 0; i < arrayCounter; i++) {
            if (messageIdArray[i] != null && messageIdArray[i].equals(searchId)) {
                String type = "Unknown";
                if (sentMessagesArray[i] != null) type = "Sent";
                if (disregardedMessagesArray[i] != null) type = "Disregarded";
                if (storedMessagesArray[i] != null) type = "Stored";
                
                return "--- Record Located ---\n" +
                       "Message ID: " + messageIdArray[i] + "\n" +
                       "Recipient Cell: " + recipientArray[i] + "\n" +
                       "Routing Type Classification: " + type + "\n" +
                       "Security Hash Assignment: " + messageHashArray[i];
            }
        }
        return "Message ID '" + searchId + "' could not be found inside the processing database.";
    }

    // Feature D: Delete a message completely out of the parallel arrays by tracking ID
    public boolean deleteMessageByID(String targetId) {
        for (int i = 0; i < arrayCounter; i++) {
            if (messageIdArray[i] != null && messageIdArray[i].equals(targetId)) {
                // Clear index parameters across all tracking arrays
                messageIdArray[i] = null;
                messageHashArray[i] = null;
                recipientArray[i] = null;
                sentMessagesArray[i] = null;
                disregardedMessagesArray[i] = null;
                storedMessagesArray[i] = null;
                return true;
            }
        }
        return false;
    }

    // Feature E: General comprehensive data storage summary report layout
    public String generateSystemReport() {
        StringBuilder sb = new StringBuilder("=========================================\n");
        sb.append("      SYSTEM STORAGE ATTRIBUTION REPORT     \n");
        sb.append("=========================================\n");
        
        int recordCount = 0;
        for (int i = 0; i < arrayCounter; i++) {
            if (messageIdArray[i] != null) {
                recordCount++;
                sb.append("Record #").append(recordCount).append("\n")
                  .append("  [ID]: ").append(messageIdArray[i]).append("\n")
                  .append("  [Hash]: ").append(messageHashArray[i]).append("\n")
                  .append("  [Recipient]: ").append(recipientArray[i]).append("\n");
                if (sentMessagesArray[i] != null) sb.append("  [Status]: Sent\n");
                if (disregardedMessagesArray[i] != null) sb.append("  [Status]: Disregarded\n");
                if (storedMessagesArray[i] != null) sb.append("  [Status]: Stored\n");
                sb.append("-----------------------------------------\n");
            }
        }
        return recordCount == 0 ? "The storage arrays are empty." : sb.toString();
    }

    // Setters & Getters
    public void setRecipientCell(String cell) { this.recipientCell = cell; }
    public void setMessageContent(String msg) { this.messageContent = msg; }
    public void setMessageID(String id) { this.messageID = id; }
    public void setMessageHash(String hash) { this.messageHash = hash; }
    public String getDeliveryStatus() { return deliveryStatus; }
    
    // Test helper injection utilities
    public static void mockResetArrays() { arrayCounter = 0; totalMessagesSent = 0; }
}