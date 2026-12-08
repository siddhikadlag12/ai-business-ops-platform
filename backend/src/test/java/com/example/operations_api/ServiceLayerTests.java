package com.example.operations_api;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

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

        assertEquals(1, service.listRequests().size());
    }

    @Test
    void shouldCreateRequest() {
        RequestService service = new RequestService();

        OperationsRequest request = service.createRequest(
                "New laptop",
                "IT support",
                "High",
                "Siddhi"
        );

        assertEquals("New laptop", request.getTitle());
        assertEquals("Open", request.getStatus());
        assertEquals(2, service.listRequests().size());
    }

    @Test
    void shouldRejectBlankTitle() {
        RequestService service = new RequestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createRequest(
                        " ",
                        "IT support",
                        "High",
                        "Siddhi"
                )
        );
    }

    @Test
    void shouldRejectInvalidPriority() {
        RequestService service = new RequestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createRequest(
                        "New laptop",
                        "IT support",
                        "Urgent",
                        "Siddhi"
                )
        );
    }
}