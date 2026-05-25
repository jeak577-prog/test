/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.mavenproject5;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    // =========================
    // REGISTRATION TESTS
    // =========================

    @Test
    public void testValidRegistration() {
        Registration reg = new Registration();

        String result = reg.registerUser(
                "user_name",
                "Password1!",
                "+27831234567"
        );

        assertEquals(
                "Username and password successfully captured.",
                result
        );
    }

    @Test
    public void testInvalidUsername() {
        Registration reg = new Registration();

        String result = reg.registerUser(
                "username",
                "Password1!",
                "+27831234567"
        );

        assertEquals(
                "Username is not correctly formatted.",
                result
        );
    }

    @Test
    public void testInvalidPassword() {
        Registration reg = new Registration();

        String result = reg.registerUser(
                "user_name",
                "password",
                "+27831234567"
        );

        assertEquals(
                "Password is not correctly formatted.",
                result
        );
    }

    @Test
    public void testInvalidPhoneNumber() {
        Registration reg = new Registration();

        String result = reg.registerUser(
                "user_name",
                "Password1!",
                "0831234567"
        );

        assertEquals(
                "Cell phone number is incorrectly formatted.",
                result
        );
    }

    // =========================
    // LOGIN TESTS
    // =========================

    @Test
    public void testSuccessfulLogin() {

        Registration reg = new Registration();

        reg.registerUser(
                "user_name",
                "Password1!",
                "+27831234567"
        );

        Login login = new Login(reg);

        String result =
                login.returnLoginStatus(
                        "user_name",
                        "Password1!"
                );

        assertTrue(result.contains("Welcome"));
    }

    @Test
    public void testFailedLogin() {

        Registration reg = new Registration();

        reg.registerUser(
                "user_name",
                "Password1!",
                "+27831234567"
        );

        Login login = new Login(reg);

        String result =
                login.returnLoginStatus(
                        "wrongUser",
                        "wrongPass"
                );

        assertEquals(
                "Login failed.",
                result
        );
    }

    // =========================
    // MESSAGE TESTS
    // =========================

    @Test
    public void testRecipientValidationSuccess() {

        Message msg =
                new Message(
                        "+278312345",
                        "Hello there",
                        1
                );

        assertEquals(
                "Cell phone number successfully captured.",
                msg.checkRecipientCell()
        );
    }

    @Test
    public void testRecipientValidationFailure() {

        Message msg =
                new Message(
                        "083123456789",
                        "Hello there",
                        1
                );

        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code.",
                msg.checkRecipientCell()
        );
    }

    @Test
    public void testMessageLengthValid() {

        Message msg =
                new Message(
                        "+278312345",
                        "Short message",
                        1
                );

        assertEquals(
                "Message ready to send.",
                msg.validateMessageLength()
        );
    }

    @Test
    public void testMessageLengthTooLong() {

        String longMessage = "A".repeat(251);

        Message msg =
                new Message(
                        "+278312345",
                        longMessage,
                        1
                );

        assertTrue(
                msg.validateMessageLength()
                        .contains("Message exceeds 250 characters")
        );
    }

    @Test
    public void testSendMessage() {

        Message msg =
                new Message(
                        "+278312345",
                        "Test Message",
                        1
                );

        msg.send();

        assertTrue(msg.isSent());
    }

    @Test
    public void testMessageHashGenerated() {

        Message msg =
                new Message(
                        "+278312345",
                        "Hello World",
                        1
                );

        assertNotNull(msg.getMessageHash());
        assertFalse(msg.getMessageHash().isEmpty());
    }
}