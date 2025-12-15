const API_BASE = 'http://localhost:8080';

// Helper for Fetch
async function apiCall(endpoint, method = 'GET', body = null) {
    const options = {
        method,
        headers: {
            'Content-Type': 'application/json'
        }
    };
    if (body) options.body = JSON.stringify(body);

    try {
        const res = await fetch(`${API_BASE}${endpoint}`, options);
        if (!res.ok) {
            const errorText = await res.text();
            throw new Error(`API Error: ${res.status} ${errorText}`);
        }
        // Handle void responses or text
        const text = await res.text();
        return text ? JSON.parse(text) : null;
    } catch (err) {
        console.error(err);
        alert('Operation failed: ' + err.message);
        return null;
    }
}

// Global User Info
const USER_ID = localStorage.getItem('userId');
const ROLE = localStorage.getItem('role');

// Redirect to index.html only if trying to access dashboard without authentication (and not on index.html)
if (!ROLE || !USER_ID) {
    // Only redirect if we're on a protected page (not index.html)
    const currentPage = window.location.pathname.split('/').pop();
    if (currentPage && currentPage !== 'index.html' && currentPage !== '') {
        window.location.href = 'index.html';
    }
}

function logout() {
    localStorage.clear();
    window.location.href = 'index.html';
}
