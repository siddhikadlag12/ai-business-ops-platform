
package com.example.operations_api;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.example.operations_api.dto.ListRequestsQuery;
import com.example.operations_api.dto.RequestPage;
import com.example.operations_api.model.OperationsRequest;
import com.example.operations_api.model.User;
import com.example.operations_api.service.RequestService;
import com.example.operations_api.service.UserService;

class ServiceLayerTests {

    @Test
    void shouldListUsers() {
        UserService service = new UserService();
        assertEquals(2, service.listUsers().size());
    }

    @Test
    void shouldFindUserById() {
        UserService service = new UserService();
        User user = service.findUserById(1);
        assertEquals("Asha Rao", user.getName());
    }

    @Test
    void shouldThrowExceptionForMissingUser() {
        UserService service = new UserService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.findUserById(99)
        );
    }

    @Test
    void shouldListRequests() {
        RequestService service = new RequestService();

        RequestPage result = service.listRequests(
                new ListRequestsQuery(null, null, 1, 5)
        );

        assertEquals(3, result.total());
        assertEquals(3, result.items().size());
    }

    @Test
    void shouldCreateRequest() {
        RequestService service = new RequestService();

        OperationsRequest request = service.createRequest(
                "New laptop", "IT support", "High", "Siddhi"
        );

        assertEquals("New laptop", request.getTitle());
        assertEquals("Open", request.getStatus());

        RequestPage result = service.listRequests(
                new ListRequestsQuery(null, null, 1, 5)
        );

        assertEquals(4, result.total());
    }

    @Test
    void shouldRejectBlankTitle() {
        RequestService service = new RequestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createRequest(
                        " ", "IT support", "High", "Siddhi"
                )
        );
    }

    @Test
    void shouldRejectInvalidPriority() {
        RequestService service = new RequestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createRequest(
                        "New laptop", "IT support", "Urgent", "Siddhi"
                )
        );
    }

    @Test
    void shouldFilterRequestsByStatus() {
        RequestService service = new RequestService();

        RequestPage result = service.listRequests(
                new ListRequestsQuery("Open", null, 1, 5)
        );

        assertEquals(1, result.total());
        assertEquals("Open", result.items().get(0).getStatus());
    }

    @Test
    void shouldRejectInvalidPage() {
        RequestService service = new RequestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.listRequests(
                        new ListRequestsQuery(null, null, 0, 5)
                )
        );
    }
        @Test
    void shouldFilterRequestsByPriority() {
        RequestService service = new RequestService();

        RequestPage result = service.listRequests(
                new ListRequestsQuery(null, "High", 1, 5)
        );

        assertEquals(1, result.total());
        assertEquals("High", result.items().get(0).getPriority());
    }

    @Test
    void shouldFilterRequestsByStatusAndPriority() {
        RequestService service = new RequestService();

        RequestPage result = service.listRequests(
                new ListRequestsQuery("Open", "High", 1, 5)
        );

        assertEquals(1, result.total());
        assertEquals("Open", result.items().get(0).getStatus());
        assertEquals("High", result.items().get(0).getPriority());
    }

    @Test
    void shouldReturnEmptyResultsForPageBeyondEnd() {
        RequestService service = new RequestService();

        RequestPage result = service.listRequests(
                new ListRequestsQuery(null, null, 10, 5)
        );

        assertTrue(result.items().isEmpty());
        assertEquals(3, result.total());
    }

    @Test
    void shouldRejectLimitGreaterThanMaximum() {
        RequestService service = new RequestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.listRequests(
                        new ListRequestsQuery(null, null, 1, 51)
                )
        );
    }

    @Test
    void shouldThrowExceptionForMissingRequest() {
        RequestService service = new RequestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.findRequestById(999)
        );
    }
}
