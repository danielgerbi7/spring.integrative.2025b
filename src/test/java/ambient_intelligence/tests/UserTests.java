package ambient_intelligence.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class UserTests {
    /**
     * Unit tests for UserLogicImpl service.
     *
     * These tests validate user creation, update, and login behavior,
     * including input validation and persistence logic.
     */

    @Test
    @DisplayName("Create user successfully with valid input")
    public void testCreateUserSuccessfully() {
        // GIVEN a valid user object with username, email, and role
        // WHEN createUser is called
        // THEN the returned user should have the systemId filled in
        //      and match the provided values
    }

    @Test
    @DisplayName("Fail to create user with invalid email")
    public void testCreateUserInvalidEmailThrowsException() {
        // GIVEN a user with an improperly formatted email
        // WHEN createUser is called
        // THEN a RuntimeException should be thrown due to invalid email
    }

    @Test
    @DisplayName("Update existing user's username and avatar")
    public void testUpdateUserSuccessfully() {
        // GIVEN an existing user stored in the database
        // WHEN updateUser is called with new username and avatar
        // THEN the existing user entity should be updated accordingly
    }

    @Test
    @DisplayName("Login succeeds with existing user credentials")
    public void testLoginWithExistingUser() {
        // GIVEN a user exists in the system with matching email and system ID
        // WHEN login is called with that user's credentials
        // THEN the method should return the corresponding UserBoundary
    }

    @Test
    @DisplayName("Login fails with non-existing user credentials")
    public void testLoginWithNonExistingUser() {
        // GIVEN no user exists with the given email and system ID
        // WHEN login is called
        // THEN the method should return an empty Optional
    }

}
