const isLocalLiveServer = ["localhost", "127.0.0.1"].includes(window.location.hostname)
    && window.location.port !== "808";
const api = isLocalLiveServer
    ? `${window.location.protocol}//${window.location.hostname}:808/api`
    : "/api";
const endpoints = {
    departments: "departments",
    assets: "assets",
    users: "users",
    requests: "requests",
    updates: "maintenance-updates",
    "maintenance-updates": "maintenance-updates"
};

function message(text, type = "success") {
    const box = document.getElementById("message");
    box.textContent = text;
    box.className = "message " + type;
}

function show(id) {
    document.querySelectorAll("main section").forEach(section => {
        section.classList.add("hidden");
    });
    document.getElementById(id).classList.remove("hidden");
    window.scrollTo({ top: 0, behavior: "smooth" });
}

async function call(path, options = {}) {
    const response = await fetch(`${api}/${path}`, {
        ...options,
        headers: {
            "Content-Type": "application/json",
            ...options.headers
        }
    });

    const text = await response.text();
    if (!response.ok) {
        throw new Error(text || "HTTP Error: " + response.status);
    }

    if (!text) {
        return null;
    }
    return response.headers.get("content-type")?.includes("application/json")
        ? JSON.parse(text)
        : text;
}

async function load(resource, target) {
    try {
        const data = await call(endpoints[resource]);
        document.getElementById(target).textContent =
            JSON.stringify(data, null, 2);
        message("Data loaded successfully!", "success");
    } catch (error) {
        message("Error: " + error.message, "error");
    }
}

async function submit(resource, data, form) {
    try {
        const result = await call(endpoints[resource], {
            method: "POST",
            body: JSON.stringify(data)
        });
        const id = result && typeof result === "object"
            ? result.department_id ?? result.assets_id ?? result.user_id
                ?? result.request_id ?? result.update_id
            : null;

        if (form) {
            form.reset();
        }
        message(
            "Created successfully!" + (id != null ? " ID: " + id : ""),
            "success"
        );
    } catch (error) {
        message("Error: " + error.message, "error");
    }
}

function createDepartment(event) {
    event.preventDefault();
    submit("departments", {
        department_name: document.getElementById("dname").value.trim(),
        building: document.getElementById("building").value.trim(),
        floor: Number(document.getElementById("floor").value)
    }, event.target);
}

function createAsset(event) {
    event.preventDefault();
    submit("assets", {
        assets_name: document.getElementById("aname").value.trim(),
        asset_code: document.getElementById("assetCode").value.trim(),
        asset_type: document.getElementById("atype").value,
        location: document.getElementById("location").value.trim(),
        date: document.getElementById("assetDate").value || null,
        asset_status: document.getElementById("assetStatus").value,
        department_id: Number(document.getElementById("adept").value)
    }, event.target);
}

function createUser(event) {
    event.preventDefault();
    submit("users", {
        name: document.getElementById("fullname").value.trim(),
        email: document.getElementById("email").value.trim(),
        password: document.getElementById("password").value,
        phone: document.getElementById("phone").value.trim(),
        role: document.getElementById("role").value,
        department_id: Number(document.getElementById("udept").value) || 0
    }, event.target);
}

function createRequest(event) {
    event.preventDefault();
    submit("requests", {
        title: document.getElementById("title").value.trim(),
        description: document.getElementById("description").value.trim(),
        priority: document.getElementById("priority").value,
        user_id: Number(document.getElementById("requestUser").value),
        asset_id: Number(document.getElementById("requestAsset").value)
    }, event.target);
}

async function assignTechnician(event) {
    event.preventDefault();
    const requestId = Number(document.getElementById("assignRequest").value);
    const technicianId = Number(document.getElementById("assignTechnician").value);
    try {
        await call(`requests/${requestId}/assign/${technicianId}`, {
            method: "PUT"
        });
        event.target.reset();
        message("Technician assigned successfully.", "success");
    } catch (error) {
        message("Error: " + error.message, "error");
    }
}

function createUpdate(event) {
    event.preventDefault();
    submit("updates", {
        request_id: Number(document.getElementById("updateRequest").value),
        tevhnician_id: Number(document.getElementById("updateTechnician").value),
        update_description: document.getElementById("updateDescription").value.trim(),
        updated_status: document.getElementById("updateStatus").value || null
    }, event.target);
}
