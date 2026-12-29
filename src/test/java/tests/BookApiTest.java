package tests;

import config.TestData;
import core.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BookApiTest extends BaseTest {
    @Test
    @DisplayName("Books endpoint returns a non-empty collection")
    void getBooks() {
        Response r = bookClient.getBooks();
        assertThat(r.statusCode()).isEqualTo(200);
        List<String> titles = r.jsonPath().getList("books.title");
        assertThat(titles).isNotEmpty().doesNotContainNull();
    }

    @Test
    @DisplayName("Book endpoint returns an existing ISBN")
    void getBookByIsbn() {
        Response r = bookClient.getBook(TestData.EXISTING_BOOK_ISBN);
        assertThat(r.statusCode()).isEqualTo(200);
        assertThat(r.jsonPath().getString("isbn")).isEqualTo(TestData.EXISTING_BOOK_ISBN);
        assertThat(r.jsonPath().getString("title")).isNotBlank();
    }

    @Test
    @DisplayName("Book endpoint rejects an unknown ISBN")
    void unknownIsbn() {
        Response r = bookClient.getBook(TestData.UNKNOWN_BOOK_ISBN);
        assertThat(r.statusCode()).isEqualTo(400);
        assertThat(r.jsonPath().getString("message")).containsIgnoringCase("ISBN");
    }
}