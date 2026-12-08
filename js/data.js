
// Load requests from the JSON file
export async function loadRequests() {
    const response = await fetch("../data/requests.json");

    if (!response.ok) {
        throw new Error("Unable to load requests");
    }

    const requests = await response.json();

    return requests;
}

// Add a new request to the array
export function addRequest(requests, newRequest) {
    requests.push(newRequest);
    return requests;
}
