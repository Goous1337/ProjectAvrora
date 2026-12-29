package tests;

import config.TestData;
import core.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AccountApiTest extends BaseTest {
    @Test
    @DisplayName("Create user and remove it after verification")
    void createAndCleanup() {
        String username = TestData.uniqueUsername();
        Response created = accountClient.createUser(username, TestData.VALID_PASSWORD);
        assertThat(created.statusCode()).isEqualTo(201);
        String id = created.jsonPath().getString(TestData.USER_ID_FIELD_CREATE);
        assertThat(id).isNotBlank();
        String token = accountClient.generateToken(username, TestData.VALID_PASSWORD).jsonPath().getString(TestData.TOKEN_FIELD);
        assertThat(token).isNotBlank();
        try {
            assertThat(created.jsonPath().getString("username")).isEqualTo(username);
        } finally {
            accountClient.deleteUser(id, token);
        }
    }

    @Test
    @DisplayName("Generate token for a newly created test account")
    void generateToken() {
        String username = TestData.uniqueUsername();
        Response created = accountClient.createUser(username, TestData.VALID_PASSWORD);
        assertThat(created.statusCode()).isEqualTo(201);
        String id = created.jsonPath().getString(TestData.USER_ID_FIELD_CREATE);
        try {
            Response token = accountClient.generateToken(username, TestData.VALID_PASSWORD);
            assertThat(token.statusCode()).isEqualTo(200);
            assertThat(token.jsonPath().getString(TestData.TOKEN_FIELD)).isNotBlank();
            assertThat(token.jsonPath().getString("status")).isEqualTo(TestData.SUCCESS_STATUS);
        } finally {
            String token = accountClient.generateToken(username, TestData.VALID_PASSWORD).jsonPath().getString(TestData.TOKEN_FIELD);
            if (token != null && !token.isBlank()) accountClient.deleteUser(id, token);
        }
    }

    @Test
    @DisplayName("Get user by UUID and clean up")
    void getUserById() {
        String username = TestData.uniqueUsername();
        Response created = accountClient.createUser(username, TestData.VALID_PASSWORD);
        assertThat(created.statusCode()).isEqualTo(201);
        String id = created.jsonPath().getString(TestData.USER_ID_FIELD_CREATE);
        String token = accountClient.generateToken(username, TestData.VALID_PASSWORD).jsonPath().getString(TestData.TOKEN_FIELD);
        try {
            Response user = accountClient.getUser(id, token);
            assertThat(user.statusCode()).isEqualTo(200);
            assertThat(user.jsonPath().getString(TestData.USER_ID_FIELD_GET)).isEqualTo(id);
            assertThat(user.jsonPath().getString("username")).isEqualTo(username);
        } finally {
            accountClient.deleteUser(id, token);
        }
    }

    @Test
    @DisplayName("Delete user invalidates subsequent lookup")
    void deleteUser() {
        String username = TestData.uniqueUsername();
        Response created = accountClient.createUser(username, TestData.VALID_PASSWORD);
        assertThat(created.statusCode()).isEqualTo(201);
        String id = created.jsonPath().getString(TestData.USER_ID_FIELD_CREATE);
        String token = accountClient.generateToken(username, TestData.VALID_PASSWORD).jsonPath().getString(TestData.TOKEN_FIELD);
        assertThat(accountClient.deleteUser(id, token).statusCode()).isEqualTo(204);
        assertThat(accountClient.getUser(id, token).statusCode()).isIn(401, 404);
    }
}