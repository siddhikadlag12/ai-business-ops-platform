
import { loadRequests, addRequest } from "./data.js";

// Get HTML elements
const requestForm = document.querySelector("#request-form");
const formMessage = document.querySelector("#form-message");
const requestsTableBody = document.querySelector("#requests-table-body");

// Store requests in browser memory
let requests = [];

// Display requests in the HTML table
function displayRequests() {
    requestsTableBody.innerHTML = "";

    if (requests.length === 0) {
        requestsTableBody.innerHTML = `
            <tr>
                <td colspan="5">No requests available.</td>
            </tr>
        `;
        return;
    }

    requests.forEach((request) => {
        const row = document.createElement("tr");

        const requestId = `REQ-${String(request.id).padStart(3, "0")}`;

        const statusClass = {
            "Open": "status-open",
            "In Progress": "status-progress",
            "Completed": "status-completed",
            "Closed": "status-completed"
        };

        row.innerHTML = `
            <td>${requestId}</td>
            <td></td>
            <td></td>
            <td></td>
            <td>
                <span class="status ${statusClass[request.status] || "status-open"}"></span>
            </td>
        `;

        // Insert user-provided text safely
        row.children[1].textContent = request.title;
        row.children[2].textContent = request.category;
        row.children[3].textContent = request.priority;
        row.querySelector(".status").textContent = request.status;

        requestsTableBody.appendChild(row);
    });
}

// Load sample requests from JSON
async function initializeRequests() {
    try {
        requestsTableBody.innerHTML = `
            <tr>
                <td colspan="5">Loading requests...</td>
            </tr>
        `;

        requests = await loadRequests();

        displayRequests();

        console.log("Requests loaded successfully:", requests);

    } catch (error) {
        console.error("Error loading requests:", error);

        requestsTableBody.innerHTML = `
            <tr>
                <td colspan="5">
                    Unable to load requests. Please try again.
                </td>
            </tr>
        `;
    }
}

// Handle new request form submission
requestForm.addEventListener("submit", (event) => {
    event.preventDefault();

    if (!requestForm.checkValidity()) {
        requestForm.reportValidity();
        return;
    }

    const formData = new FormData(requestForm);

    const newRequest = {
        id: requests.length > 0
            ? Math.max(...requests.map(request => request.id)) + 1
            : 1,
        title: formData.get("title").trim(),
        category: formData.get("category"),
        priority: formData.get("priority"),
        status: "Open",
        requestedBy: "Siddhi",
        description: formData.get("description").trim()
    };

    if (!newRequest.title || !newRequest.description) {
        formMessage.textContent = "Please complete all fields.";
        return;
    }

    addRequest(requests, newRequest);

    displayRequests();

    formMessage.textContent =
        `Request "${newRequest.title}" submitted successfully!`;

    requestForm.reset();

    console.log("New request added:", newRequest);
});

// Start the application
initializeRequests();
