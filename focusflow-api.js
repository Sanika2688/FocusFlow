const BASE_URL = "http://localhost:8080/api";

async function ffRegister(username, email, password) {
    const res = await fetch(`${BASE_URL}/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, email, password })
    });
    return res.text();
}

async function ffLogin(email, password) {
    const res = await fetch(`${BASE_URL}/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    });
    const text = await res.text();
    if (res.ok && text.startsWith("Login successful:")) {
        const username = text.split(":")[1];
        localStorage.setItem("username", username);
        return { success: true, username };
    }
    return { success: false, message: text };
}

async function ffSaveLog(durationSeconds, update) {
    const username = localStorage.getItem("username");
    if (!username) return;
    await fetch(`${BASE_URL}/logs`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, durationSeconds, update })
    });
}

async function ffGetSessions(username) {
    const res = await fetch(`${BASE_URL}/sessions/${username}`);
    if (!res.ok) return [];
    return res.json();
}

async function ffTriggerAggregation() {
    const res = await fetch(`${BASE_URL}/sessions/aggregate`, { method: "POST" });
    return res.text();
}