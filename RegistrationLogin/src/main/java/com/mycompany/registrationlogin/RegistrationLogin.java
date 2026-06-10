package com.mycompany.registrationlogin;

import java.util.Scanner;

/**
 * @author Oratile
 */
public class RegistrationLogin {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LoginClass auth = new LoginClass();

        System.out.println("--- QUICKCHAT ACCOUNT REGISTRATION ---");
        System.out.print("Enter First Name: ");
        String first = input.nextLine();
        System.out.print("Enter Last Name: ");
        String last = input.nextLine();
        
        String username = "";
        while (true) {
            System.out.print("Enter Username: ");
            username = input.nextLine();
            if (auth.checkUserName(username)) break;
            System.out.println("Invalid username layout configuration.");
        }
        
        String password = "";
        while (true) {
            System.out.print("Enter Password: ");
            password = input.nextLine();
            if (auth.checkPasswordComplexity(password)) break;
            System.out.println("Invalid password format rules.");
        }
        
        String cell = "";
        while (true) {
            System.out.print("Enter Phone Number: ");
            cell = input.nextLine();
            if (auth.checkCellPhoneNumber(cell)) break;
            System.out.println("Invalid number format layout.");
        }
        
        String regStatus = auth.registerUser(username, password, cell);
        System.out.println("\n" + regStatus);
        
        if (regStatus.contains("successfully")) {
            System.out.println("\n--- SIGN IN ---");
            boolean loginSuccessful = false;

            while (!loginSuccessful) {
                System.out.print("Username: ");
                String logUsername = input.nextLine();
                System.out.print("Password: ");
                String logPassword = input.nextLine();
                loginSuccessful = auth.loginUser(logUsername, logPassword);
                System.out.println(auth.returnLoginStatus(loginSuccessful, first, last));
            }

            System.out.println("\n=================================");
            System.out.println("Welcome to QuickChat.");
            System.out.println("=================================");

            boolean appRunning = true;
            Message coreAppEngine = new Message();

            while (appRunning) {
                System.out.println("\n--- MAIN NAVIGATION MENU ---");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Display Stored Report Menu Options");
                System.out.println("4) Print All Storage Summary Matrix Report");
                System.out.println("5) Quit");
                System.out.print("Select choice: ");
                String choice = input.nextLine();
                
                if (choice.equals("1")) {
                    System.out.print("\nHow many messages do you wish to enter? ");
                    int numMessages = Integer.parseInt(input.nextLine());
                    
                    for (int i = 0; i < numMessages; i++) {
                        System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");
                        Message msgObj = new Message();
                        
                        String generatedId = msgObj.generateRandomID();
                        msgObj.setMessageID(generatedId);
                        System.out.println("Tracking ID allocated: " + generatedId);
                        
                        while (true) {
                            System.out.print("Enter Recipient Cell Number: ");
                            String recCell = input.nextLine();
                            String valMsg = msgObj.checkRecipientCell(recCell);
                            System.out.println(valMsg);
                            if (valMsg.contains("successfully captured")) {
                                msgObj.setRecipientCell(recCell);
                                break;
                            }
                        }
                        
                        while (true) {
                            System.out.print("Enter Message Content: ");
                            String content = input.nextLine();
                            String lengthStatus = msgObj.checkMessageLength(content);
                            System.out.println(lengthStatus);
                            if (lengthStatus.equals("Message ready to send.")) {
                                msgObj.setMessageContent(content);
                                break;
                            }
                        }
                        
                        msgObj.setMessageHash(msgObj.createMessageHash(generatedId, "Hi Mike, can you join us for dinner tonight?")); 
                        
                        System.out.println("\nSelect Action:\n1 - Send Message\n2 - Disregard Message\n3 - Store Message");
                        System.out.print("Choice: ");
                        int actionChoice = Integer.parseInt(input.nextLine());
                        System.out.println(msgObj.SentMessage(actionChoice));
                    }

                } else if (choice.equals("2")) {
                    System.out.println("\nComing Soon.");
                } else if (choice.equals("3")) {
                    // Part 3 Dedicated Secondary Arrays Handling Feature Option Choice Menu Loop
                    System.out.println("\n--- DATA ARRAYS SUB-MENU ---");
                    System.out.println("a) View all stored destinations and recipients");
                    System.out.println("b) View longest message currently logged in storage");
                    System.out.println("c) Search records database by unique Tracking ID");
                    System.out.println("d) Delete record out of parallel storage by tracking ID");
                    System.out.print("Sub-choice assignment option letters: ");
                    String sub = input.nextLine().toLowerCase();
                    
                    if (sub.equals("a")) {
                        System.out.println("\n" + coreAppEngine.displayStoredRecipients());
                    } else if (sub.equals("b")) {
                        System.out.println("\n" + coreAppEngine.displayLongestStoredMessage());
                    } else if (sub.equals("c")) {
                        System.out.print("Enter the Message ID code to look up: ");
                        String sid = input.nextLine();
                        System.out.println("\n" + coreAppEngine.searchByMessageID(sid));
                    } else if (sub.equals("d")) {
                        System.out.print("Enter target tracking ID string to drop: ");
                        String did = input.nextLine();
                        boolean dropped = coreAppEngine.deleteMessageByID(did);
                        System.out.println(dropped ? "\n>>> Success: Record dropped cleanly out of system storage matrix arrays." : "\n>>> Error: Tracking code record not found.");
                    } else {
                        System.out.println("Invalid nested operations letter flag choice.");
                    }

                } else if (choice.equals("4")) {
                    System.out.println("\n" + coreAppEngine.generateSystemReport());
                } else if (choice.equals("5")) {
                    System.out.println("\nExiting system database console pipeline. Goodbye!");
                    appRunning = false;
                } else {
                    System.out.println("Invalid numeric options selection parameters configuration.");
                }
            }
        }
    }
}